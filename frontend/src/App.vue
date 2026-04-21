<template>
  <div>
    <h1>体育馆管理系统（无数据库版）</h1>

    <div class="grid">
      <div class="card">
        <h3>场馆总数</h3>
        <div>{{ dashboard.totalVenues }}</div>
      </div>
      <div class="card">
        <h3>会员总数</h3>
        <div>{{ dashboard.totalMembers }}</div>
      </div>
      <div class="card">
        <h3>预约总数</h3>
        <div>{{ dashboard.totalBookings }}</div>
      </div>
      <div class="card">
        <h3>有效预约</h3>
        <div>{{ dashboard.activeBookings }}</div>
      </div>
    </div>

    <div class="row">
      <div class="panel">
        <h3>新增场馆</h3>
        <input v-model="venueForm.name" placeholder="场馆名称" />
        <input v-model="venueForm.type" placeholder="类型，如篮球" />
        <input v-model.number="venueForm.capacity" type="number" placeholder="容量" />
        <select v-model="venueForm.status">
          <option value="开放中">开放中</option>
          <option value="维护中">维护中</option>
        </select>
        <button @click="createVenue">保存场馆</button>
      </div>

      <div class="panel">
        <h3>新增会员</h3>
        <input v-model="memberForm.name" placeholder="会员姓名" />
        <input v-model="memberForm.phone" placeholder="手机号" />
        <select v-model="memberForm.level">
          <option value="普通">普通</option>
          <option value="VIP">VIP</option>
        </select>
        <button @click="createMember">保存会员</button>
      </div>

      <div class="panel">
        <h3>新增预约</h3>
        <select v-model.number="bookingForm.venueId">
          <option disabled value="0">选择场馆</option>
          <option v-for="v in venues" :key="v.id" :value="v.id">{{ v.name }}</option>
        </select>
        <select v-model.number="bookingForm.memberId">
          <option disabled value="0">选择会员</option>
          <option v-for="m in members" :key="m.id" :value="m.id">{{ m.name }}</option>
        </select>
        <input v-model="bookingForm.bookingDate" type="date" />
        <input v-model="bookingForm.timeSlot" placeholder="时间段，如18:00-19:00" />
        <button @click="createBooking">保存预约</button>
      </div>
    </div>

    <div class="panel" style="margin-top: 12px;">
      <h3>场馆列表</h3>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>名称</th><th>类型</th><th>容量</th><th>状态</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="v in venues" :key="v.id">
            <td>{{ v.id }}</td><td>{{ v.name }}</td><td>{{ v.type }}</td><td>{{ v.capacity }}</td><td>{{ v.status }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="panel" style="margin-top: 12px;">
      <h3>预约列表</h3>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>场馆ID</th><th>会员ID</th><th>日期</th><th>时间段</th><th>状态</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="b in bookings" :key="b.id">
            <td>{{ b.id }}</td><td>{{ b.venueId }}</td><td>{{ b.memberId }}</td><td>{{ b.bookingDate }}</td><td>{{ b.timeSlot }}</td><td>{{ b.status }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { api } from './api'

const dashboard = reactive({ totalVenues: 0, totalMembers: 0, totalBookings: 0, activeBookings: 0 })
const venues = ref([])
const members = ref([])
const bookings = ref([])

const venueForm = reactive({ name: '', type: '', capacity: 0, status: '开放中' })
const memberForm = reactive({ name: '', phone: '', level: '普通' })
const bookingForm = reactive({ venueId: 0, memberId: 0, bookingDate: '', timeSlot: '' })

async function loadData() {
  const [dashboardData, venueData, memberData, bookingData] = await Promise.all([
    api.getDashboard(),
    api.getVenues(),
    api.getMembers(),
    api.getBookings()
  ])

  Object.assign(dashboard, dashboardData)
  venues.value = venueData
  members.value = memberData
  bookings.value = bookingData
}

async function createVenue() {
  if (!venueForm.name || !venueForm.type || !venueForm.capacity) return
  await api.addVenue(venueForm)
  Object.assign(venueForm, { name: '', type: '', capacity: 0, status: '开放中' })
  await loadData()
}

async function createMember() {
  if (!memberForm.name || !memberForm.phone) return
  await api.addMember(memberForm)
  Object.assign(memberForm, { name: '', phone: '', level: '普通' })
  await loadData()
}

async function createBooking() {
  if (!bookingForm.venueId || !bookingForm.memberId || !bookingForm.bookingDate || !bookingForm.timeSlot) return
  await api.addBooking(bookingForm)
  Object.assign(bookingForm, { venueId: 0, memberId: 0, bookingDate: '', timeSlot: '' })
  await loadData()
}

onMounted(loadData)
</script>
