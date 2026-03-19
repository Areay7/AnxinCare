<template>
  <router-link :to="to" class="action-card">
    <div class="action-icon">{{ icon }}</div>
    <div>
      <h3>{{ title }}</h3>
      <p>{{ description }}</p>
    </div>
  </router-link>
</template>

<script setup lang="ts">
defineProps<{
  icon: string
  title: string
  description: string
  to: string
}>()
</script>
