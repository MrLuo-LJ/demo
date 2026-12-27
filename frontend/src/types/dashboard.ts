/** 单项运营指标的展示数据。 */
export interface MetricItem { label: string; value: string; note: string }
/** 大屏接口返回的数据结构。 */
export interface DashboardData { metrics: MetricItem[]; updatedAt: number }
