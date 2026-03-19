<template>
  <div class="shell">
    <main class="page-shell">
      <router-view />
    </main>
    <nav class="bottom-nav">
      <router-link to="/">首页</router-link>
      <router-link to="/reminders">提醒</router-link>
      <router-link to="/emergency">紧急</router-link>
      <router-link to="/profile">档案</router-link>
    </nav>
  </div>
</template>
