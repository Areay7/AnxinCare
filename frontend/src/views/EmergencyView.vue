<template>
  <section class="page">
    <AppHeader title="紧急协助" subtitle="优先判断风险，再决定对话和联动动作" badge="高敏检测" />

    <StatusBanner
      label="当前机制"
      value="NORMAL / WARNING / EMERGENCY"
      description="系统按状态机切换响应策略，必要时优先通知家属或社区联系人。"
    />

    <section class="panel">
      <div class="panel-title-row">
        <h2>最近事件</h2>
        <span>高优先级</span>
      </div>
      <article v-for="event in events" :key="String(event.id)" class="event-card">
        <div class="event-row">
          <strong>{{ event.detectedLevel }}</strong>
          <span>{{ event.eventTime }}</span>
        </div>
        <p>{{ event.triggerText }}</p>
        <small>{{ event.voiceGuidanceText }}</small>
      </article>
    </section>

    <section class="panel soft-panel">
      <div class="panel-title-row">
        <h2>处理流程</h2>
        <span>安全优先</span>
      </div>
      <ol class="flow-list">
        <li>识别高风险语音或文本输入</li>
        <li>进入 WARNING / EMERGENCY 状态</li>
        <li>播报简洁语音指导并记录事件</li>
        <li>必要时通知紧急联系人</li>
      </ol>
    </section>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import AppHeader from '../components/AppHeader.vue'
import StatusBanner from '../components/StatusBanner.vue'
import { getEmergencyEvents } from '../api/client'

type EmergencyItem = {
  id: number | string
  detectedLevel: string
  eventTime: string
  triggerText: string
  voiceGuidanceText: string
}

const events = ref<EmergencyItem[]>([
  {
    id: 1,
    detectedLevel: 'WARNING',
    eventTime: '2026-03-19 09:20:00',
    triggerText: '我现在有点胸闷，想坐一下。',
    voiceGuidanceText: '请先坐下深呼吸，如果加重我会立刻联系家属。'
  }
])

onMounted(async () => {
  try {
    events.value = (await getEmergencyEvents()) as unknown as EmergencyItem[]
  } catch (error) {
    console.warn('emergency fallback', error)
  }
})
</script>
