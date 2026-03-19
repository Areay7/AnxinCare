<template>
  <section class="page">
    <AppHeader title="老人档案" subtitle="资料简单明了，家属与照护重点一眼可见" badge="已建档" />

    <section class="panel">
      <div class="panel-title-row">
        <h2>基础信息</h2>
        <span>{{ profile.emergencyState }}</span>
      </div>
      <div class="info-list">
        <div>
          <span>姓名</span>
          <strong>{{ profile.name }}</strong>
        </div>
        <div>
          <span>偏好称呼</span>
          <strong>{{ profile.preferredName }}</strong>
        </div>
        <div>
          <span>联系电话</span>
          <strong>{{ profile.phone }}</strong>
        </div>
        <div>
          <span>居住地址</span>
          <strong>{{ profile.address }}</strong>
        </div>
      </div>
    </section>

    <section class="panel">
      <div class="panel-title-row">
        <h2>健康备注</h2>
        <span>重点关注</span>
      </div>
      <p>{{ profile.medicalNotes }}</p>
    </section>

    <section class="panel soft-panel">
      <div class="panel-title-row">
        <h2>紧急联系人</h2>
        <span>{{ contacts.length }} 人</span>
      </div>
      <article v-for="contact in contacts" :key="String(contact.id)" class="contact-card">
        <div>
          <strong>{{ contact.name }}</strong>
          <p>{{ contact.relationType }}</p>
        </div>
        <div class="contact-meta">
          <span>{{ contact.phone }}</span>
          <small>优先级 {{ contact.priorityLevel }}</small>
        </div>
      </article>
    </section>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import AppHeader from '../components/AppHeader.vue'
import { getUserProfile } from '../api/client'

type Profile = {
  name: string
  preferredName: string
  phone: string
  address: string
  medicalNotes: string
  emergencyState: string
}

type Contact = {
  id: number | string
  name: string
  relationType: string
  phone: string
  priorityLevel: number
}

const profile = ref<Profile>({
  name: '李秀兰',
  preferredName: '兰姨',
  phone: '13800001111',
  address: '上海市浦东新区安心路18号',
  medicalNotes: '高血压，需按时服药',
  emergencyState: 'NORMAL'
})

const contacts = ref<Contact[]>([
  {
    id: 1,
    name: '王建国',
    relationType: '儿子',
    phone: '13900001111',
    priorityLevel: 1
  },
  {
    id: 2,
    name: '周敏',
    relationType: '社区网格员',
    phone: '13700002222',
    priorityLevel: 2
  }
])

onMounted(async () => {
  try {
    const payload = await getUserProfile()
    profile.value = payload.profile as Profile
    contacts.value = payload.emergencyContacts as Contact[]
  } catch (error) {
    console.warn('profile fallback', error)
  }
})
</script>
