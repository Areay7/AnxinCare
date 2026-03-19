<template>
  <header class="app-header">
    <div>
      <p class="eyebrow">语音优先 · 安全优先</p>
      <h1>{{ title }}</h1>
      <p class="subtitle">{{ subtitle }}</p>
    </div>
    <div class="badge">{{ badge }}</div>
  </header>
</template>

<script setup lang="ts">
defineProps<{
  title: string
  subtitle: string
  badge: string
}>()
</script>
