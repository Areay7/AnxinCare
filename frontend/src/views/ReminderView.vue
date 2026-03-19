<template>
  <section class="page">
    <AppHeader title="提醒管理" subtitle="把每天重要的事情，用最直接的方式记住" badge="2 个进行中" />

    <section class="panel">
      <div class="panel-title-row">
        <h2>今日提醒</h2>
        <span>语音播报</span>
      </div>
      <div class="timeline-list">
        <article v-for="item in reminders" :key="String(item.id)" class="timeline-item">
          <div class="timeline-dot"></div>
          <div>
            <strong>{{ item.title }}</strong>
            <p>{{ item.content }}</p>
            <small>{{ item.parsedTimeText }} · {{ item.reminderType }}</small>
          </div>
        </article>
      </div>
    </section>

    <section class="panel soft-panel">
      <div class="panel-title-row">
        <h2>后续扩展建议</h2>
        <span>NLP 时间解析</span>
      </div>
      <p>下一步可以把语音输入、自然语言时间解析、提醒确认回执和 Redis 延迟队列接进来。</p>
    </section>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import AppHeader from '../components/AppHeader.vue'
import { getReminders } from '../api/client'

type ReminderItem = {
  id: number | string
  title: string
  content: string
  reminderType: string
  parsedTimeText: string
}

const reminders = ref<ReminderItem[]>([
  {
    id: 1,
    title: '早晨服药提醒',
    content: '请在早餐后服用降压药。',
    reminderType: 'MEDICATION',
    parsedTimeText: '每天 08:30'
  },
  {
    id: 2,
    title: '散步提醒',
    content: '下午四点到楼下散步二十分钟。',
    reminderType: 'HEALTH',
    parsedTimeText: '每天 16:00'
  }
])

onMounted(async () => {
  try {
    reminders.value = (await getReminders()) as unknown as ReminderItem[]
  } catch (error) {
    console.warn('reminder fallback', error)
  }
})
</script>
