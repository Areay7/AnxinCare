<template>
  <section class="page">
    <AppHeader title="安心伴" subtitle="让陪伴、提醒与紧急照护更简单" badge="今日平稳" />

    <StatusBanner
      label="系统状态"
      :value="statusText"
      :description="statusDescription"
    />

    <section class="panel">
      <div class="panel-title-row">
        <h2>快捷入口</h2>
        <span>移动端优先</span>
      </div>
      <div class="card-grid">
        <QuickActionCard icon="聊" title="陪伴对话" description="查看最近问候摘要与陪伴记录" to="/" />
        <QuickActionCard icon="醒" title="提醒管理" description="服药、运动、复诊都能统一安排" to="/reminders" />
        <QuickActionCard icon="护" title="紧急协助" description="高敏感风险检测与家属联动" to="/emergency" />
        <QuickActionCard icon="档" title="老人档案" description="基础信息、健康备注、紧急联系人" to="/profile" />
      </div>
    </section>

    <section class="panel">
      <div class="panel-title-row">
        <h2>今日摘要</h2>
        <span>{{ summaryDate }}</span>
      </div>
      <article class="summary-card">
        <strong>{{ latestSummary.title }}</strong>
        <p>{{ latestSummary.content }}</p>
      </article>
    </section>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import AppHeader from '../components/AppHeader.vue'
import QuickActionCard from '../components/QuickActionCard.vue'
import StatusBanner from '../components/StatusBanner.vue'
import { getChatSummaries, getHealth } from '../api/client'

const healthStatus = ref('UP')
const latestSummary = ref({
  title: '早间陪伴已完成',
  content: '用户表示昨晚睡眠一般，系统已提醒早餐后测量血压并按时服药。'
})

const summaryDate = computed(() => '2026-03-19')
const statusText = computed(() => (healthStatus.value === 'UP' ? '运行正常' : '需要检查'))
const statusDescription = computed(() =>
  healthStatus.value === 'UP'
    ? '聊天、提醒、紧急协助和用户档案模块均已就绪。'
    : '服务暂不可达，页面当前展示本地兜底数据。'
)

onMounted(async () => {
  try {
    const health = await getHealth()
    healthStatus.value = String(health.status || 'UP')

    const summaries = await getChatSummaries()
    if (summaries.length > 0) {
      latestSummary.value = {
        title: '最新陪伴摘要',
        content: String(summaries[0].summaryText || latestSummary.value.content)
      }
    }
  } catch (error) {
    console.warn('home fallback', error)
    healthStatus.value = 'DEGRADED'
  }
})
</script>
