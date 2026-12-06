<template>
  <div class="screen">
    <header class="screen-header">
      <h1>智政云枢 · 数据大屏</h1>
      <div class="meta">
        <span>{{ scopeText }}</span>
        <span>更新于 {{ updatedAt }}</span>
      </div>
    </header>

    <section class="kpis">
      <div class="kpi" v-for="k in kpis" :key="k.label">
        <div class="num">{{ k.value }}</div>
        <div class="label">{{ k.label }}</div>
      </div>
    </section>

    <section class="panels">
      <div class="panel">
        <h3>账单收缴情况</h3>
        <div class="bar-row" v-for="f in fees" :key="f.name">
          <span class="bar-label">{{ f.name }}</span>
          <div class="bar"><i :style="{ width: f.rate + '%' }"></i></div>
          <em>{{ f.paid }}/{{ f.total }}（{{ f.rate }}%）</em>
        </div>
      </div>

      <div class="panel">
        <h3>党建 / 就业</h3>
        <div class="mini-grid">
          <div class="mini"><b>{{ party.activities }}</b><span>党员活动</span></div>
          <div class="mini"><b>{{ party.duesPayments }}</b><span>党费缴纳</span></div>
          <div class="mini"><b>{{ emp.jobPosts }}</b><span>招聘岗位</span></div>
          <div class="mini"><b>{{ emp.applications }}</b><span>岗位申请</span></div>
        </div>
        <h3 style="margin-top:18px;">账单总览</h3>
        <div class="mini-grid">
          <div class="mini"><b>{{ bill.totalCount }}</b><span>账单总数</span></div>
          <div class="mini"><b>{{ bill.paidCount }}</b><span>已缴</span></div>
          <div class="mini"><b>{{ bill.unpaidCount }}</b><span>未缴</span></div>
          <div class="mini"><b>{{ bill.paymentRate }}%</b><span>收缴率</span></div>
        </div>
      </div>
    </section>

    <footer class="screen-footer">数据每 15 秒自动刷新 · 非管理员仅显示本村范围</footer>
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted } from 'vue'
import request from '@/utils/request'

export default {
  name: 'DataScreen',
  setup() {
    const kpis = ref([])
    const fees = ref([])
    const party = ref({ activities: 0, duesPayments: 0 })
    const emp = ref({ jobPosts: 0, applications: 0 })
    const bill = ref({ totalCount: 0, paidCount: 0, unpaidCount: 0, paymentRate: 0 })
    const scopeText = ref('全部村')
    const updatedAt = ref('--')
    let timer = null

    const fmtName = {
      waterFee: '水费', heatingFee: '取暖费', medicalFee: '医疗费',
      sanitaryFee: '卫生费', landContractFee: '土地承包费', landIrrigationFee: '土地灌溉费'
    }

    const load = async () => {
      try {
        const res = await request({ url: '/village/dashboard', method: 'get' })
        const d = (res && res.data) || {}
        const ov = d.overview || {}
        kpis.value = [
          { label: '居民', value: ov.population || 0 },
          { label: '家庭户', value: ov.families || 0 },
          { label: '农田', value: ov.fields || 0 },
          { label: '党员', value: (d.partyMemberStats && d.partyMemberStats.totalCount) || 0 },
          { label: '退役军人', value: (d.veteranStats && d.veteranStats.totalCount) || 0 },
          { label: '残疾人', value: (d.disabledPersonStats && d.disabledPersonStats.totalCount) || 0 }
        ]
        const fs = d.feeStats || {}
        fees.value = Object.keys(fs).map(k => ({
          name: fmtName[k] || k,
          total: fs[k].totalCount || 0,
          paid: fs[k].paidCount || 0,
          rate: fs[k].paymentRate || 0
        }))
        party.value = d.partyStats || { activities: 0, duesPayments: 0 }
        emp.value = d.employmentStats || { jobPosts: 0, applications: 0 }
        bill.value = d.billSummary || { totalCount: 0, paidCount: 0, unpaidCount: 0, paymentRate: 0 }
        scopeText.value = (d.scope && d.scope.all) ? '全部村' : ('本村（ID ' + (d.scope && d.scope.villageId) + '）')
        updatedAt.value = new Date().toLocaleTimeString('zh-CN')
      } catch (e) {
        // ignore
      }
    }

    onMounted(() => { load(); timer = setInterval(load, 15000) })
    onUnmounted(() => { if (timer) clearInterval(timer) })

    return { kpis, fees, party, emp, bill, scopeText, updatedAt }
  }
}
</script>

<style scoped>
.screen {
  min-height: 100vh;
  padding: 24px;
  box-sizing: border-box;
  background: radial-gradient(circle at 20% 0%, #123a5c 0%, #071a2b 45%, #030b14 100%);
  color: #dbeafe;
  font-family: 'Helvetica Neue', Arial, sans-serif;
}
.screen-header { display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 8px; }
.screen-header h1 { margin: 0; font-size: 26px; letter-spacing: 2px; color: #7dd3fc; }
.meta { display: flex; gap: 16px; font-size: 13px; color: #93c5fd; }
.kpis { display: grid; grid-template-columns: repeat(6, 1fr); gap: 16px; margin: 22px 0; }
.kpi { background: linear-gradient(160deg, rgba(37,99,235,.25), rgba(2,132,199,.12)); border: 1px solid rgba(125,211,252,.25); border-radius: 12px; padding: 18px; text-align: center; }
.kpi .num { font-size: 34px; font-weight: 700; color: #38bdf8; }
.kpi .label { margin-top: 6px; font-size: 14px; color: #bae6fd; }
.panels { display: grid; grid-template-columns: 1.4fr 1fr; gap: 18px; }
.panel { background: rgba(15,40,64,.55); border: 1px solid rgba(125,211,252,.2); border-radius: 12px; padding: 18px; }
.panel h3 { margin: 0 0 14px; color: #7dd3fc; font-size: 16px; }
.bar-row { display: flex; align-items: center; gap: 10px; margin-bottom: 12px; font-size: 13px; }
.bar-label { width: 84px; color: #cbd5e1; }
.bar { flex: 1; height: 12px; background: rgba(148,163,184,.18); border-radius: 6px; overflow: hidden; }
.bar i { display: block; height: 100%; background: linear-gradient(90deg, #22d3ee, #3b82f6); }
.bar-row em { width: 120px; text-align: right; color: #93c5fd; font-style: normal; }
.mini-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 10px; }
.mini { background: rgba(37,99,235,.16); border: 1px solid rgba(125,211,252,.18); border-radius: 10px; padding: 12px; text-align: center; }
.mini b { display: block; font-size: 24px; color: #38bdf8; }
.mini span { font-size: 12px; color: #bae6fd; }
.screen-footer { margin-top: 20px; text-align: center; font-size: 12px; color: #64748b; }

@media (max-width: 900px) {
  .screen { padding: 12px; }
  .screen-header h1 { font-size: 20px; }
  .kpis { grid-template-columns: repeat(3, 1fr); gap: 10px; }
  .kpi .num { font-size: 24px; }
  .panels { grid-template-columns: 1fr; }
  .mini-grid { grid-template-columns: repeat(2, 1fr); }
  .bar-row em { width: 96px; }
}
@media (max-width: 480px) {
  .kpis { grid-template-columns: repeat(2, 1fr); }
  .bar-label { width: 66px; }
}
</style>
