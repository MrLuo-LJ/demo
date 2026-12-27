import { graphic, type EChartsOption } from 'echarts'

/** 大屏图表共用的坐标轴视觉样式。 */
const axisStyle = {
  axisLine: { lineStyle: { color: '#294153' } },
  axisLabel: { color: '#91a8b7' },
  splitLine: { lineStyle: { color: 'rgba(70,110,130,.18)' } },
}

/** 访问量趋势折线图配置。 */
export const visitTrendOption: EChartsOption = {
  tooltip: { trigger: 'axis' },
  grid: { left: 42, right: 20, top: 28, bottom: 28 },
  xAxis: { type: 'category', data: ['00:00', '04:00', '08:00', '12:00', '16:00', '20:00'], ...axisStyle },
  yAxis: { type: 'value', ...axisStyle },
  series: [{
    type: 'line',
    smooth: true,
    symbol: 'none',
    data: [320, 450, 780, 620, 1100, 930],
    lineStyle: { color: '#20d6ea', width: 3 },
    areaStyle: {
      color: new graphic.LinearGradient(0, 0, 0, 1, [
        { offset: 0, color: 'rgba(32,214,234,.32)' },
        { offset: 1, color: 'rgba(32,214,234,0)' },
      ]),
    },
  }],
}

/** 业务类型占比环形图配置。 */
export const businessCompositionOption: EChartsOption = {
  tooltip: { trigger: 'item' },
  legend: { bottom: 0, textStyle: { color: '#9db2c0' } },
  series: [{
    type: 'pie',
    radius: ['48%', '72%'],
    center: ['50%', '45%'],
    label: { color: '#d9e8ef' },
    data: [
      { value: 42, name: '线上零售' },
      { value: 28, name: '生活服务' },
      { value: 18, name: '企业采购' },
      { value: 12, name: '其他' },
    ],
    color: ['#20d6ea', '#438cff', '#8b74ff', '#37d6a0'],
  }],
}

/** 区域业务量横向柱状图配置。 */
export const regionDistributionOption: EChartsOption = {
  tooltip: {},
  grid: { left: 50, right: 20, top: 22, bottom: 24 },
  xAxis: { type: 'value', ...axisStyle },
  yAxis: {
    type: 'category',
    data: ['华南', '西南', '华北', '华东', '华中'],
    axisLabel: { color: '#91a8b7' },
    axisLine: { show: false },
  },
  series: [{
    type: 'bar',
    data: [420, 560, 680, 960, 740],
    barWidth: 13,
    itemStyle: { borderRadius: [0, 8, 8, 0], color: '#3f9cff' },
  }],
}
