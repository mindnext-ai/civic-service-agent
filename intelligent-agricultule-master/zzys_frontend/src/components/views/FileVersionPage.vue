<template>
  <div class="fv-page">
    <div class="fv-header">
      <h2>文件版本管理</h2>
      <button class="btn" @click="loadFiles">刷新</button>
    </div>
    <div class="fv-table-wrap">
      <table class="fv-table">
        <thead>
          <tr>
            <th>ID</th><th>文件名</th><th>分类</th><th>当前版本</th>
            <th>上传人</th><th>上传时间</th><th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="f in files" :key="f.id">
            <td>{{ f.id }}</td>
            <td>{{ f.name }}</td>
            <td>{{ f.category || '未分类' }}</td>
            <td>v{{ f.version || 1 }}</td>
            <td>{{ f.userName || '-' }}</td>
            <td>{{ f.createTime || '-' }}</td>
            <td>
              <button class="link" @click="openVersions(f)">版本历史</button>
            </td>
          </tr>
          <tr v-if="!files.length"><td colspan="7" class="empty">暂无文件</td></tr>
        </tbody>
      </table>
    </div>

    <div v-if="showDialog" class="fv-mask" @click.self="showDialog=false">
      <div class="fv-dialog">
        <div class="fv-dialog-head">
          <h3>版本历史 · {{ currentFile.name }}</h3>
          <button class="close" @click="showDialog=false">×</button>
        </div>
        <table class="fv-table">
          <thead>
            <tr><th>版本</th><th>文件名</th><th>分类</th><th>上传时间</th><th>操作</th></tr>
          </thead>
          <tbody>
            <tr v-for="v in versions" :key="v.id">
              <td>v{{ v.version }}</td>
              <td>{{ v.name }}</td>
              <td>{{ v.category || '-' }}</td>
              <td>{{ v.createTime || '-' }}</td>
              <td>
                <button class="link" @click="downloadVersion(v)">下载</button>
                <button class="link" @click="restoreVersion(v)">恢复此版本</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

export default {
  name: 'FileVersionPage',
  setup() {
    const files = ref([])
    const versions = ref([])
    const currentFile = ref({})
    const showDialog = ref(false)

    const loadFiles = async () => {
      try {
        const res = await request({ url: '/uploadFile', method: 'get' })
        files.value = (res && res.data) || []
      } catch (e) { files.value = [] }
    }

    const openVersions = async (f) => {
      currentFile.value = f
      showDialog.value = true
      try {
        const res = await request({ url: `/uploadFile/${f.id}/versions`, method: 'get' })
        versions.value = (res && res.data) || []
      } catch (e) { versions.value = [] }
    }

    const downloadVersion = async (v) => {
      try {
        const token = localStorage.getItem('token')
        const resp = await fetch(`/api/uploadFile/versions/${v.id}/download`, {
          headers: { Authorization: 'Bearer ' + token }
        })
        if (!resp.ok) { alert('下载失败'); return }
        const blob = await resp.blob()
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url; a.download = v.name; a.click()
        window.URL.revokeObjectURL(url)
      } catch (e) { alert('下载失败') }
    }

    const restoreVersion = async (v) => {
      if (!confirm(`确认恢复到 v${v.version} 吗？`)) return
      try {
        await request({ url: `/uploadFile/${currentFile.value.id}/restore/${v.id}`, method: 'post' })
        alert('恢复成功')
        await openVersions(currentFile.value)
        await loadFiles()
      } catch (e) { alert('恢复失败') }
    }

    onMounted(loadFiles)
    return { files, versions, currentFile, showDialog, loadFiles, openVersions, downloadVersion, restoreVersion }
  }
}
</script>

<style scoped>
.fv-page { padding: 20px; }
.fv-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 14px; }
.fv-header h2 { margin: 0; font-size: 20px; }
.btn { background: #2563eb; color: #fff; border: none; border-radius: 6px; padding: 8px 14px; cursor: pointer; }
.fv-table-wrap { overflow-x: auto; background: #fff; border-radius: 8px; }
.fv-table { width: 100%; border-collapse: collapse; font-size: 14px; }
.fv-table th, .fv-table td { padding: 10px 12px; border-bottom: 1px solid #eef2f7; text-align: left; white-space: nowrap; }
.fv-table th { background: #f7f9fc; color: #334155; }
.link { background: none; border: none; color: #2563eb; cursor: pointer; padding: 0 6px; }
.empty { text-align: center; color: #94a3b8; }
.fv-mask { position: fixed; inset: 0; background: rgba(0,0,0,.45); display: flex; align-items: center; justify-content: center; padding: 16px; }
.fv-dialog { background: #fff; border-radius: 10px; width: 760px; max-width: 96vw; max-height: 86vh; overflow: auto; padding: 16px; }
.fv-dialog-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 10px; }
.fv-dialog-head h3 { margin: 0; font-size: 16px; }
.close { background: none; border: none; font-size: 22px; cursor: pointer; }
</style>
