/**
 * 日期时间工具类
 * 提供常用的日期时间处理方法
 */

import dayjs from 'dayjs'
import 'dayjs/locale/zh-cn'
import relativeTime from 'dayjs/plugin/relativeTime'
import customParseFormat from 'dayjs/plugin/customParseFormat'
import isBetween from 'dayjs/plugin/isBetween'

// 配置dayjs
dayjs.locale('zh-cn')
dayjs.extend(relativeTime)
dayjs.extend(customParseFormat)
dayjs.extend(isBetween)

/**
 * 日期时间工具类
 */
export class DateUtils {
  /**
   * 获取当前日期时间
   */
  static now() {
    return dayjs()
  }

  /**
   * 获取当前日期
   */
  static today() {
    return dayjs().startOf('day')
  }

  /**
   * 格式化日期时间
   */
  static format(date, format = 'YYYY-MM-DD HH:mm:ss') {
    if (!date) return null
    return dayjs(date).format(format)
  }

  /**
   * 格式化日期
   */
  static formatDate(date, format = 'YYYY-MM-DD') {
    return this.format(date, format)
  }

  /**
   * 格式化时间
   */
  static formatTime(date, format = 'HH:mm:ss') {
    return this.format(date, format)
  }

  /**
   * 解析日期字符串
   */
  static parse(dateString, format = 'YYYY-MM-DD HH:mm:ss') {
    if (!dateString) return null
    return dayjs(dateString, format)
  }

  /**
   * 解析日期
   */
  static parseDate(dateString, format = 'YYYY-MM-DD') {
    return this.parse(dateString, format)
  }

  /**
   * 计算两个日期之间的天数
   */
  static daysBetween(startDate, endDate) {
    if (!startDate || !endDate) return 0
    return dayjs(endDate).diff(dayjs(startDate), 'day')
  }

  /**
   * 计算两个日期之间的小时数
   */
  static hoursBetween(startDate, endDate) {
    if (!startDate || !endDate) return 0
    return dayjs(endDate).diff(dayjs(startDate), 'hour')
  }

  /**
   * 计算两个日期之间的分钟数
   */
  static minutesBetween(startDate, endDate) {
    if (!startDate || !endDate) return 0
    return dayjs(endDate).diff(dayjs(startDate), 'minute')
  }

  /**
   * 添加天数
   */
  static addDays(date, days) {
    if (!date) return null
    return dayjs(date).add(days, 'day')
  }

  /**
   * 添加小时
   */
  static addHours(date, hours) {
    if (!date) return null
    return dayjs(date).add(hours, 'hour')
  }

  /**
   * 添加分钟
   */
  static addMinutes(date, minutes) {
    if (!date) return null
    return dayjs(date).add(minutes, 'minute')
  }

  /**
   * 获取指定日期的开始时间
   */
  static startOfDay(date) {
    if (!date) return null
    return dayjs(date).startOf('day')
  }

  /**
   * 获取指定日期的结束时间
   */
  static endOfDay(date) {
    if (!date) return null
    return dayjs(date).endOf('day')
  }

  /**
   * 获取指定月份的开始日期
   */
  static startOfMonth(date) {
    if (!date) return null
    return dayjs(date).startOf('month')
  }

  /**
   * 获取指定月份的结束日期
   */
  static endOfMonth(date) {
    if (!date) return null
    return dayjs(date).endOf('month')
  }

  /**
   * 获取指定年份的开始日期
   */
  static startOfYear(date) {
    if (!date) return null
    return dayjs(date).startOf('year')
  }

  /**
   * 获取指定年份的结束日期
   */
  static endOfYear(date) {
    if (!date) return null
    return dayjs(date).endOf('year')
  }

  /**
   * 判断是否为同一天
   */
  static isSameDay(date1, date2) {
    if (!date1 || !date2) return false
    return dayjs(date1).isSame(dayjs(date2), 'day')
  }

  /**
   * 判断是否为同一月
   */
  static isSameMonth(date1, date2) {
    if (!date1 || !date2) return false
    return dayjs(date1).isSame(dayjs(date2), 'month')
  }

  /**
   * 判断是否为同一年
   */
  static isSameYear(date1, date2) {
    if (!date1 || !date2) return false
    return dayjs(date1).isSame(dayjs(date2), 'year')
  }

  /**
   * 判断日期是否在指定范围内
   */
  static isBetween(date, startDate, endDate) {
    if (!date || !startDate || !endDate) return false
    return dayjs(date).isBetween(dayjs(startDate), dayjs(endDate), null, '[]')
  }

  /**
   * 判断日期是否在今天之前
   */
  static isBeforeToday(date) {
    if (!date) return false
    return dayjs(date).isBefore(dayjs(), 'day')
  }

  /**
   * 判断日期是否在今天之后
   */
  static isAfterToday(date) {
    if (!date) return false
    return dayjs(date).isAfter(dayjs(), 'day')
  }

  /**
   * 判断日期是否是今天
   */
  static isToday(date) {
    if (!date) return false
    return dayjs(date).isSame(dayjs(), 'day')
  }

  /**
   * 获取相对时间描述
   */
  static fromNow(date) {
    if (!date) return null
    return dayjs(date).fromNow()
  }

  /**
   * 获取相对时间描述（中文）
   */
  static fromNowZh(date) {
    if (!date) return null
    return dayjs(date).fromNow()
  }

  /**
   * 获取年龄
   */
  static getAge(birthDate) {
    if (!birthDate) return null
    return dayjs().diff(dayjs(birthDate), 'year')
  }

  /**
   * 获取月份列表
   */
  static getMonths(startDate, endDate) {
    if (!startDate || !endDate) return []
    const months = []
    let current = dayjs(startDate).startOf('month')
    const end = dayjs(endDate).startOf('month')
    
    while (current.isSameOrBefore(end)) {
      months.push({
        value: current.format('YYYY-MM'),
        label: current.format('YYYY年MM月')
      })
      current = current.add(1, 'month')
    }
    
    return months
  }

  /**
   * 获取年份列表
   */
  static getYears(startYear, endYear) {
    const years = []
    for (let year = startYear; year <= endYear; year++) {
      years.push({
        value: year,
        label: `${year}年`
      })
    }
    return years
  }

  /**
   * 获取日期范围
   */
  static getDateRange(type) {
    const now = dayjs()
    switch (type) {
      case 'today':
        return {
          start: now.startOf('day'),
          end: now.endOf('day')
        }
      case 'yesterday':
        const yesterday = now.subtract(1, 'day')
        return {
          start: yesterday.startOf('day'),
          end: yesterday.endOf('day')
        }
      case 'thisWeek':
        return {
          start: now.startOf('week'),
          end: now.endOf('week')
        }
      case 'lastWeek':
        const lastWeek = now.subtract(1, 'week')
        return {
          start: lastWeek.startOf('week'),
          end: lastWeek.endOf('week')
        }
      case 'thisMonth':
        return {
          start: now.startOf('month'),
          end: now.endOf('month')
        }
      case 'lastMonth':
        const lastMonth = now.subtract(1, 'month')
        return {
          start: lastMonth.startOf('month'),
          end: lastMonth.endOf('month')
        }
      case 'thisYear':
        return {
          start: now.startOf('year'),
          end: now.endOf('year')
        }
      case 'lastYear':
        const lastYear = now.subtract(1, 'year')
        return {
          start: lastYear.startOf('year'),
          end: lastYear.endOf('year')
        }
      default:
        return null
    }
  }
}

export default DateUtils










