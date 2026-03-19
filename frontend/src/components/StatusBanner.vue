<template>
  <section class="status-banner">
    <div>
      <p class="eyebrow">{{ label }}</p>
      <strong>{{ value }}</strong>
    </div>
    <p>{{ description }}</p>
  </section>
</template>

<script setup lang="ts">
defineProps<{
  label: string
  value: string
  description: string
}>()
</script>
