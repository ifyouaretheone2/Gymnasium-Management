<template>
  <div class="app-container">
    <transition name="toast">
      <div v-if="toast.show" :class="['toast-notification', `toast-${toast.type}`]">
        <span class="toast-icon">
          <svg v-if="toast.type === 'success'" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
            <path d="M22 11.08V12C21.9988 14.1564 21.3005 16.2547 20.0093 17.9818C18.7182 19.709 16.9033 20.9725 14.8354 21.5839C12.7674 22.1953 10.5573 22.1219 8.53447 21.3746C6.51168 20.6273 4.78465 19.2461 3.61096 17.4371C2.43727 15.628 1.87979 13.4881 2.02168 11.3363C2.16356 9.18455 2.99721 7.13631 4.39828 5.49706C5.79935 3.85781 7.69279 2.71537 9.79619 2.24013C11.8996 1.7649 14.1003 1.98232 16.07 2.85999" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
            <path d="M22 4L12 14.01L9 11.01" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
          <svg v-else-if="toast.type === 'error'" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
            <circle cx="12" cy="12" r="10" stroke="currentColor" stroke-width="2"/>
            <path d="M15 9L9 15M9 9L15 15" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          </svg>
          <svg v-else-if="toast.type === 'warning'" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
            <path d="M12 9V13M12 17H12.01M10.29 3.86L1.82 18C1.66221 18.2713 1.57462 18.58 1.57462 18.895C1.57462 19.21 1.66221 19.5187 1.82 19.79C1.97779 20.0613 2.19748 20.2934 2.46163 20.4681C2.72578 20.6429 3.02608 20.7551 3.33502 20.7962C3.64396 20.8373 3.95522 20.806 4.245 20.704L20.755 4.70401C21.0448 4.60198 21.306 4.47067 21.515 4.25397C21.724 4.03726 21.8735 3.74394 21.9487 3.42967C22.0239 3.1154 22.0224 2.79153 21.9444 2.47943C21.8663 2.16733 21.7146 1.87709 21.505 1.64601C21.2954 1.41493 21.0351 1.25129 20.75 1.17901C20.4649 1.10672 20.1705 1.12836 19.8934 1.24151C19.6163 1.35466 19.3677 1.55518 19.17 1.82001L10.29 3.86Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
        </span>
        <span class="toast-message">{{ toast.message }}</span>
      </div>
    </transition>

    <header class="header">
      <div class="header-content">
        <div class="header-left">
          <div class="logo">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M12 2L2 7L12 12L22 7L12 2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              <path d="M2 17L12 22L22 17" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              <path d="M2 12L12 17L22 12" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
            </svg>
          </div>
          <div class="header-title">
            <h1>体育馆管理系统</h1>
            <span class="header-subtitle">无数据库版</span>
          </div>
        </div>
        <div class="header-right">
          <div class="header-info">
            <span class="info-label">系统状态</span>
            <span class="info-status online">运行中</span>
          </div>
        </div>
      </div>
    </header>

    <main class="main-content">
      <section class="dashboard-section">
        <div class="section-header">
          <h2 class="section-title">数据概览</h2>
          <div class="section-divider"></div>
        </div>
        <div class="stats-grid">
          <div class="stat-card">
            <div class="stat-icon venue-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M3 21H21" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M4 21V10L12 4L20 10V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M9 21V12H15V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.totalVenues }}</div>
              <div class="stat-label">场馆总数</div>
            </div>
            <div class="stat-trend up">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M7 17L17 7" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M7 7H17V17" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
          </div>

          <div class="stat-card">
            <div class="stat-icon member-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M17 21V19C17 17.9391 16.5786 16.9217 15.8284 16.1716C15.0783 15.4214 14.0609 15 13 15H5C3.93913 15 2.92172 15.4214 2.17157 16.1716C1.42143 16.9217 1 17.9391 1 19V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M9 11C11.2091 11 13 9.20914 13 7C13 4.79086 11.2091 3 9 3C6.79086 3 5 4.79086 5 7C5 9.20914 6.79086 11 9 11Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M23 21V19C22.9993 18.1137 22.7044 17.2528 22.1614 16.5523C21.6184 15.8519 20.8581 15.3516 20.005 15.13" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M16 3.13C16.8604 3.35031 17.623 3.8507 18.1676 4.55232C18.7122 5.25394 19.0078 6.11683 19.0078 7.005C19.0078 7.89317 18.7122 8.75606 18.1676 9.45768C17.623 10.1593 16.8604 10.6597 16 10.88" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.totalMembers }}</div>
              <div class="stat-label">会员总数</div>
            </div>
            <div class="stat-trend up">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M7 17L17 7" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M7 7H17V17" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
          </div>

          <div class="stat-card">
            <div class="stat-icon booking-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M8 2V4M16 2V4M3 10H21M6 4H18C19.1046 4 20 4.89543 20 6V20C20 21.1046 19.1046 22 18 22H6C4.89543 22 4 21.1046 4 20V6C4 4.89543 4.89543 4 6 4Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M12 13H16M12 17H16M8 13H8.01M8 17H8.01" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.totalBookings }}</div>
              <div class="stat-label">预约总数</div>
            </div>
            <div class="stat-trend up">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M7 17L17 7" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M7 7H17V17" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
          </div>

          <div class="stat-card active">
            <div class="stat-icon active-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M22 11.08V12C21.9988 14.1564 21.3005 16.2547 20.0093 17.9818C18.7182 19.709 16.9033 20.9725 14.8354 21.5839C12.7674 22.1953 10.5573 22.1219 8.53447 21.3746C6.51168 20.6273 4.78465 19.2461 3.61096 17.4371C2.43727 15.628 1.87979 13.4881 2.02168 11.3363C2.16356 9.18455 2.99721 7.13631 4.39828 5.49706C5.79935 3.85781 7.69279 2.71537 9.79619 2.24013C11.8996 1.7649 14.1003 1.98232 16.07 2.85999" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M22 4L12 14.01L9 11.01" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.activeBookings }}</div>
              <div class="stat-label">有效预约</div>
            </div>
            <div class="stat-trend up">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M7 17L17 7" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                <path d="M7 7H17V17" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
          </div>
        </div>
      </section>

      <section class="forms-section">
        <div class="section-header">
          <h2 class="section-title">新增管理</h2>
          <div class="section-divider"></div>
        </div>
        <div class="forms-grid">
          <div class="form-card">
            <div class="form-card-header">
              <div class="form-card-icon venue">
                <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M3 21H21" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                  <path d="M4 21V10L12 4L20 10V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                  <path d="M9 21V12H15V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
              </div>
              <h3 class="form-card-title">新增场馆</h3>
            </div>
            <div class="form-card-body">
              <div class="form-group">
                <label class="form-label">场馆名称</label>
                <input v-model="venueForm.name" placeholder="请输入场馆名称" class="form-input" />
              </div>
              <div class="form-group">
                <label class="form-label">场馆类型</label>
                <input v-model="venueForm.type" placeholder="如篮球、羽毛球" class="form-input" />
              </div>
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label">容纳人数</label>
                  <input v-model.number="venueForm.capacity" type="number" placeholder="容量" class="form-input" />
                </div>
                <div class="form-group">
                  <label class="form-label">状态</label>
                  <select v-model="venueForm.status" class="form-select">
                    <option value="开放中">开放中</option>
                    <option value="维护中">维护中</option>
                  </select>
                </div>
              </div>
              <button @click="createVenue" :disabled="loading.venue" class="btn btn-primary btn-block">
                <svg v-if="!loading.venue" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 5V19M5 12H19" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
                <svg v-else class="btn-spinner" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 2V6M12 18V22M6 12H2M22 12H18M19.07 4.93L16.24 7.76M7.76 16.24L4.93 19.07M19.07 19.07L16.24 16.24M7.76 7.76L4.93 4.93" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                </svg>
                {{ loading.venue ? '保存中...' : '保存场馆' }}
              </button>
            </div>
          </div>

          <div class="form-card">
            <div class="form-card-header">
              <div class="form-card-icon member">
                <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M17 21V19C17 17.9391 16.5786 16.9217 15.8284 16.1716C15.0783 15.4214 14.0609 15 13 15H5C3.93913 15 2.92172 15.4214 2.17157 16.1716C1.42143 16.9217 1 17.9391 1 19V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                  <path d="M9 11C11.2091 11 13 9.20914 13 7C13 4.79086 11.2091 3 9 3C6.79086 3 5 4.79086 5 7C5 9.20914 6.79086 11 9 11Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
              </div>
              <h3 class="form-card-title">新增会员</h3>
            </div>
            <div class="form-card-body">
              <div class="form-group">
                <label class="form-label">会员姓名</label>
                <input v-model="memberForm.name" placeholder="请输入会员姓名" class="form-input" />
              </div>
              <div class="form-row">
                <div class="form-group flex-2">
                  <label class="form-label">手机号码</label>
                  <input v-model="memberForm.phone" placeholder="请输入手机号" class="form-input" />
                </div>
                <div class="form-group">
                  <label class="form-label">会员等级</label>
                  <select v-model="memberForm.level" class="form-select">
                    <option value="普通">普通</option>
                    <option value="VIP">VIP</option>
                  </select>
                </div>
              </div>
              <button @click="createMember" :disabled="loading.member" class="btn btn-primary btn-block">
                <svg v-if="!loading.member" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 5V19M5 12H19" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
                <svg v-else class="btn-spinner" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 2V6M12 18V22M6 12H2M22 12H18M19.07 4.93L16.24 7.76M7.76 16.24L4.93 19.07M19.07 19.07L16.24 16.24M7.76 7.76L4.93 4.93" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                </svg>
                {{ loading.member ? '保存中...' : '保存会员' }}
              </button>
            </div>
          </div>

          <div class="form-card">
            <div class="form-card-header">
              <div class="form-card-icon booking">
                <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M8 2V4M16 2V4M3 10H21M6 4H18C19.1046 4 20 4.89543 20 6V20C20 21.1046 19.1046 22 18 22H6C4.89543 22 4 21.1046 4 20V6C4 4.89543 4.89543 4 6 4Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
              </div>
              <h3 class="form-card-title">新增预约</h3>
            </div>
            <div class="form-card-body">
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label">选择场馆</label>
                  <select v-model.number="bookingForm.venueId" class="form-select">
                    <option disabled value="0">请选择</option>
                    <option v-for="v in venues" :key="v.id" :value="v.id">{{ v.name }}</option>
                  </select>
                </div>
                <div class="form-group">
                  <label class="form-label">选择会员</label>
                  <select v-model.number="bookingForm.memberId" class="form-select">
                    <option disabled value="0">请选择</option>
                    <option v-for="m in members" :key="m.id" :value="m.id">{{ m.name }}</option>
                  </select>
                </div>
              </div>
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label">预约日期</label>
                  <input v-model="bookingForm.bookingDate" type="date" class="form-input" />
                </div>
                <div class="form-group">
                  <label class="form-label">时间段</label>
                  <input v-model="bookingForm.timeSlot" placeholder="如18:00-19:00" class="form-input" />
                </div>
              </div>
              <button @click="createBooking" :disabled="loading.booking" class="btn btn-primary btn-block">
                <svg v-if="!loading.booking" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 5V19M5 12H19" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
                <svg v-else class="btn-spinner" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 2V6M12 18V22M6 12H2M22 12H18M19.07 4.93L16.24 7.76M7.76 16.24L4.93 19.07M19.07 19.07L16.24 16.24M7.76 7.76L4.93 4.93" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                </svg>
                {{ loading.booking ? '保存中...' : '保存预约' }}
              </button>
            </div>
          </div>
        </div>
      </section>

      <section class="tables-section">
        <div class="section-header">
          <h2 class="section-title">数据列表</h2>
          <div class="section-divider"></div>
        </div>
        
        <div class="table-card">
          <div class="table-card-header">
            <div class="table-card-title">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M3 21H21" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M4 21V10L12 4L20 10V21" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
              场馆列表
            </div>
            <div class="table-card-info">
              共 <span class="highlight">{{ venues.length }}</span> 个场馆
            </div>
          </div>
          <div class="table-card-body">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th class="text-center">ID</th>
                    <th>场馆名称</th>
                    <th>类型</th>
                    <th class="text-center">容量</th>
                    <th class="text-center">状态</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="v in venues" :key="v.id" class="table-row">
                    <td class="text-center">
                      <span class="id-badge">{{ v.id }}</span>
                    </td>
                    <td>
                      <div class="cell-name">{{ v.name }}</div>
                    </td>
                    <td>
                      <span class="type-tag">{{ v.type }}</span>
                    </td>
                    <td class="text-center">
                      <span class="capacity-value">{{ v.capacity }} 人</span>
                    </td>
                    <td class="text-center">
                      <span :class="['status-badge', v.status === '开放中' ? 'status-open' : 'status-maintenance']">
                        {{ v.status }}
                      </span>
                    </td>
                  </tr>
                  <tr v-if="venues.length === 0" class="empty-row">
                    <td colspan="5" class="empty-cell">
                      <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                        <path d="M20 7L12 3L4 7M20 7L12 11M20 7V17C20 17.5304 19.7893 18.0391 19.4142 18.4142C19.0391 18.7893 18.5304 19 18 19H6C5.46957 19 4.96086 18.7893 4.58579 18.4142C4.21071 18.0391 4 17.5304 4 17V7M12 11L4 7M12 11V19" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                      </svg>
                      <p>暂无场馆数据</p>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>

        <div class="table-card">
          <div class="table-card-header">
            <div class="table-card-title">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M8 2V4M16 2V4M3 10H21M6 4H18C19.1046 4 20 4.89543 20 6V20C20 21.1046 19.1046 22 18 22H6C4.89543 22 4 21.1046 4 20V6C4 4.89543 4.89543 4 6 4Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
              预约列表
            </div>
            <div class="table-card-info">
              共 <span class="highlight">{{ bookings.length }}</span> 条预约
            </div>
          </div>
          <div class="table-card-body">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th class="text-center">ID</th>
                    <th class="text-center">场馆ID</th>
                    <th class="text-center">会员ID</th>
                    <th>预约日期</th>
                    <th>时间段</th>
                    <th class="text-center">状态</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="b in bookings" :key="b.id" class="table-row">
                    <td class="text-center">
                      <span class="id-badge">{{ b.id }}</span>
                    </td>
                    <td class="text-center">
                      <span class="id-ref">{{ b.venueId }}</span>
                    </td>
                    <td class="text-center">
                      <span class="id-ref">{{ b.memberId }}</span>
                    </td>
                    <td>
                      <div class="cell-date">
                        <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                          <path d="M8 2V4M16 2V4M3 10H21M6 4H18C19.1046 4 20 4.89543 20 6V20C20 21.1046 19.1046 22 18 22H6C4.89543 22 4 21.1046 4 20V6C4 4.89543 4.89543 4 6 4Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                        </svg>
                        {{ b.bookingDate }}
                      </div>
                    </td>
                    <td>
                      <span class="time-slot">{{ b.timeSlot }}</span>
                    </td>
                    <td class="text-center">
                      <span class="status-badge status-booked">
                        {{ b.status || '已预约' }}
                      </span>
                    </td>
                  </tr>
                  <tr v-if="bookings.length === 0" class="empty-row">
                    <td colspan="6" class="empty-cell">
                      <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                        <path d="M9 5H7C6.46957 5 5.96086 5.21071 5.58579 5.58579C5.21071 5.96086 5 6.46957 5 7V19C5 19.5304 5.21071 20.0391 5.58579 20.4142C5.96086 20.7893 6.46957 21 7 21H17C17.5304 21 18.0391 20.7893 18.4142 20.4142C18.7893 20.0391 19 19.5304 19 19V7C19 6.46957 18.7893 5.96086 18.4142 5.58579C18.0391 5.21071 17.5304 5 17 5H15M9 5C9 6.10457 9.89543 7 11 7H13C14.1046 7 15 6.10457 15 5M9 5C9 3.89543 9.89543 3 11 3H13C14.1046 3 15 3.89543 15 5M12 12H12.01M12 16H12.01M8 12H8.01M8 16H8.01M16 12H16.01M16 16H16.01" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                      </svg>
                      <p>暂无预约数据</p>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </section>
    </main>

    <footer class="footer">
      <div class="footer-content">
        <p>体育馆管理系统（无数据库版） © 2026</p>
      </div>
    </footer>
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

const loading = reactive({
  venue: false,
  member: false,
  booking: false
})

const toast = reactive({
  show: false,
  type: 'success',
  message: ''
})

function showToast(type, message) {
  console.log(`[Toast] ${type}: ${message}`)
  toast.type = type
  toast.message = message
  toast.show = true
  setTimeout(() => {
    toast.show = false
  }, 3000)
}

function validateForm(form, requiredFields) {
  for (const field of requiredFields) {
    const value = form[field]
    if (value === undefined || value === null || value === '' || value === 0) {
      return false
    }
  }
  return true
}

async function loadData() {
  try {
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
  } catch (error) {
    console.warn('[loadData] 加载数据失败:', error.message)
  }
}

async function createVenue() {
  console.log('[按钮点击] createVenue 被调用')
  console.log('[表单数据]', JSON.stringify(venueForm))
  
  if (!validateForm(venueForm, ['name', 'type', 'capacity'])) {
    console.log('[表单验证] 失败 - 缺少必填字段')
    showToast('warning', '请填写场馆名称、类型和容纳人数')
    return
  }

  loading.venue = true
  console.log('[API调用] 开始调用 addVenue')
  
  try {
    await api.addVenue(venueForm)
    console.log('[API调用] addVenue 成功')
    showToast('success', '场馆创建成功！')
    Object.assign(venueForm, { name: '', type: '', capacity: 0, status: '开放中' })
    await loadData()
  } catch (error) {
    console.error('[API调用] addVenue 失败:', error.message)
    showToast('error', error.message || '创建场馆失败')
  } finally {
    loading.venue = false
  }
}

async function createMember() {
  console.log('[按钮点击] createMember 被调用')
  console.log('[表单数据]', JSON.stringify(memberForm))
  
  if (!validateForm(memberForm, ['name', 'phone'])) {
    console.log('[表单验证] 失败 - 缺少必填字段')
    showToast('warning', '请填写会员姓名和手机号码')
    return
  }

  loading.member = true
  console.log('[API调用] 开始调用 addMember')
  
  try {
    await api.addMember(memberForm)
    console.log('[API调用] addMember 成功')
    showToast('success', '会员创建成功！')
    Object.assign(memberForm, { name: '', phone: '', level: '普通' })
    await loadData()
  } catch (error) {
    console.error('[API调用] addMember 失败:', error.message)
    showToast('error', error.message || '创建会员失败')
  } finally {
    loading.member = false
  }
}

async function createBooking() {
  console.log('[按钮点击] createBooking 被调用')
  console.log('[表单数据]', JSON.stringify(bookingForm))
  
  if (!validateForm(bookingForm, ['venueId', 'memberId', 'bookingDate', 'timeSlot'])) {
    console.log('[表单验证] 失败 - 缺少必填字段')
    showToast('warning', '请选择场馆、会员并填写预约日期和时间段')
    return
  }

  loading.booking = true
  console.log('[API调用] 开始调用 addBooking')
  
  try {
    await api.addBooking(bookingForm)
    console.log('[API调用] addBooking 成功')
    showToast('success', '预约创建成功！')
    Object.assign(bookingForm, { venueId: 0, memberId: 0, bookingDate: '', timeSlot: '' })
    await loadData()
  } catch (error) {
    console.error('[API调用] addBooking 失败:', error.message)
    showToast('error', error.message || '创建预约失败')
  } finally {
    loading.booking = false
  }
}

onMounted(() => {
  console.log('[App] 组件已挂载，开始加载数据')
  loadData()
})
</script>

<style scoped>
.app-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.header {
  background: linear-gradient(135deg, #1890ff 0%, #096dd9 100%);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04), 0 4px 16px -2px rgba(0, 0, 0, 0.03);
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  max-width: 1400px;
  margin: 0 auto;
  padding: 16px 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.logo {
  width: 48px;
  height: 48px;
  background: rgba(255, 255, 255, 0.15);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
}

.logo svg {
  width: 28px;
  height: 28px;
}

.header-title h1 {
  font-size: 22px;
  font-weight: 600;
  color: #fff;
  margin: 0;
  line-height: 1.3;
}

.header-subtitle {
  font-size: 13px;
  color: rgba(255, 255, 255, 0.8);
  display: block;
  margin-top: 2px;
}

.header-right {
  display: flex;
  align-items: center;
}

.header-info {
  display: flex;
  align-items: center;
  gap: 12px;
  background: rgba(255, 255, 255, 0.1);
  padding: 8px 16px;
  border-radius: 20px;
}

.info-label {
  font-size: 13px;
  color: rgba(255, 255, 255, 0.8);
}

.info-status {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  font-weight: 500;
  color: #fff;
}

.info-status::before {
  content: '';
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #52c41a;
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0%, 100% { opacity: 1; transform: scale(1); }
  50% { opacity: 0.6; transform: scale(1.1); }
}

.main-content {
  flex: 1;
  max-width: 1400px;
  margin: 0 auto;
  padding: 24px;
  width: 100%;
}

.dashboard-section,
.forms-section,
.tables-section {
  margin-bottom: 32px;
}

.section-header {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 20px;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #262626;
  margin: 0;
}

.section-divider {
  flex: 1;
  height: 1px;
  background: linear-gradient(90deg, #f0f0f0 0%, transparent 100%);
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.stat-card {
  background: #ffffff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03), 0 1px 6px -1px rgba(0, 0, 0, 0.02), 0 2px 4px rgba(0, 0, 0, 0.02);
  display: flex;
  align-items: center;
  gap: 16px;
  transition: all 0.25s ease;
  position: relative;
  overflow: hidden;
}

.stat-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 3px;
  background: #1890ff;
  opacity: 0;
  transition: opacity 0.25s ease;
}

.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05), 0 8px 24px -4px rgba(0, 0, 0, 0.04);
}

.stat-card:hover::before {
  opacity: 1;
}

.stat-card.active {
  background: linear-gradient(135deg, #e6f7ff 0%, #fff 100%);
  border: 1px solid rgba(24, 144, 255, 0.2);
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.stat-icon svg {
  width: 28px;
  height: 28px;
}

.venue-icon {
  background: linear-gradient(135deg, #e6f7ff 0%, #bae7ff 100%);
  color: #1890ff;
}

.member-icon {
  background: linear-gradient(135deg, #f6ffed 0%, #d9f7be 100%);
  color: #52c41a;
}

.booking-icon {
  background: linear-gradient(135deg, #fff7e6 0%, #ffe58f 100%);
  color: #faad14;
}

.active-icon {
  background: linear-gradient(135deg, #fff1f0 0%, #ffccc7 100%);
  color: #ff4d4f;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: #262626;
  line-height: 1.2;
}

.stat-label {
  font-size: 14px;
  color: #595959;
  margin-top: 4px;
}

.stat-trend {
  width: 32px;
  height: 32px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.stat-trend.up {
  background: rgba(82, 196, 26, 0.1);
  color: #52c41a;
}

.stat-trend svg {
  width: 16px;
  height: 16px;
}

.forms-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.form-card {
  background: #ffffff;
  border-radius: 12px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03), 0 1px 6px -1px rgba(0, 0, 0, 0.02), 0 2px 4px rgba(0, 0, 0, 0.02);
  overflow: hidden;
  transition: all 0.25s ease;
}

.form-card:hover {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04), 0 4px 16px -2px rgba(0, 0, 0, 0.03);
}

.form-card-header {
  padding: 20px 24px;
  background: linear-gradient(180deg, #fafafa 0%, #fff 100%);
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  align-items: center;
  gap: 12px;
}

.form-card-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.form-card-icon svg {
  width: 20px;
  height: 20px;
}

.form-card-icon.venue {
  background: rgba(24, 144, 255, 0.1);
  color: #1890ff;
}

.form-card-icon.member {
  background: rgba(82, 196, 26, 0.1);
  color: #52c41a;
}

.form-card-icon.booking {
  background: rgba(250, 173, 20, 0.1);
  color: #faad14;
}

.form-card-title {
  font-size: 16px;
  font-weight: 600;
  color: #262626;
  margin: 0;
}

.form-card-body {
  padding: 24px;
}

.form-group {
  margin-bottom: 16px;
}

.form-group:last-child {
  margin-bottom: 0;
}

.form-label {
  display: block;
  font-size: 13px;
  font-weight: 500;
  color: #595959;
  margin-bottom: 8px;
}

.form-input,
.form-select {
  width: 100%;
  padding: 10px 14px;
  font-size: 14px;
  color: #262626;
  background: #ffffff;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
  transition: all 0.15s ease;
  outline: none;
}

.form-input::placeholder {
  color: #8c8c8c;
}

.form-input:hover,
.form-select:hover {
  border-color: #40a9ff;
}

.form-input:focus,
.form-select:focus {
  border-color: #1890ff;
  box-shadow: 0 0 0 3px rgba(24, 144, 255, 0.1);
}

.form-select {
  cursor: pointer;
  appearance: none;
  background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 12 12'%3E%3Cpath fill='%238C8C8C' d='M6 8L1 3h10z'/%3E%3C/svg%3E");
  background-repeat: no-repeat;
  background-position: right 12px center;
  padding-right: 36px;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.form-row .form-group {
  margin-bottom: 0;
}

.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 10px 20px;
  font-size: 14px;
  font-weight: 500;
  border-radius: 4px;
  border: none;
  cursor: pointer;
  transition: all 0.15s ease;
  outline: none;
}

.btn svg {
  width: 16px;
  height: 16px;
}

.btn-primary {
  background: linear-gradient(135deg, #1890ff 0%, #096dd9 100%);
  color: #fff;
  box-shadow: 0 2px 6px rgba(24, 144, 255, 0.35);
}

.btn-primary:hover {
  background: linear-gradient(135deg, #40a9ff 0%, #1890ff 100%);
  transform: translateY(-1px);
  box-shadow: 0 4px 10px rgba(24, 144, 255, 0.45);
}

.btn-primary:active {
  transform: translateY(0);
  box-shadow: 0 2px 4px rgba(24, 144, 255, 0.3);
}

.btn-block {
  width: 100%;
  margin-top: 8px;
}

.table-card {
  background: #ffffff;
  border-radius: 12px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03), 0 1px 6px -1px rgba(0, 0, 0, 0.02), 0 2px 4px rgba(0, 0, 0, 0.02);
  margin-bottom: 20px;
  overflow: hidden;
}

.table-card:last-child {
  margin-bottom: 0;
}

.table-card-header {
  padding: 16px 24px;
  background: linear-gradient(180deg, #fafafa 0%, #fff 100%);
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.table-card-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 15px;
  font-weight: 600;
  color: #262626;
}

.table-card-title svg {
  width: 20px;
  height: 20px;
  color: #1890ff;
}

.table-card-info {
  font-size: 13px;
  color: #595959;
}

.table-card-info .highlight {
  color: #1890ff;
  font-weight: 600;
}

.table-card-body {
  padding: 0;
}

.table-container {
  overflow-x: auto;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table thead {
  background: #fafafa;
}

.data-table th {
  padding: 14px 16px;
  text-align: left;
  font-size: 13px;
  font-weight: 600;
  color: #595959;
  border-bottom: 1px solid #f0f0f0;
  white-space: nowrap;
}

.data-table th.text-center {
  text-align: center;
}

.data-table td {
  padding: 14px 16px;
  border-bottom: 1px solid #f0f0f0;
  font-size: 14px;
  color: #262626;
}

.data-table td.text-center {
  text-align: center;
}

.table-row {
  transition: background-color 0.15s ease;
}

.table-row:hover {
  background: #fafafa;
}

.table-row:last-child td {
  border-bottom: none;
}

.id-badge {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 32px;
  height: 24px;
  padding: 0 8px;
  background: #e6f7ff;
  color: #1890ff;
  font-size: 12px;
  font-weight: 600;
  border-radius: 4px;
}

.id-ref {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 28px;
  height: 22px;
  padding: 0 6px;
  background: #f5f5f5;
  color: #595959;
  font-size: 12px;
  font-weight: 500;
  border-radius: 4px;
}

.cell-name {
  font-weight: 500;
  color: #262626;
}

.type-tag {
  display: inline-block;
  padding: 4px 10px;
  background: rgba(24, 144, 255, 0.08);
  color: #1890ff;
  font-size: 12px;
  font-weight: 500;
  border-radius: 4px;
}

.capacity-value {
  color: #595959;
}

.status-badge {
  display: inline-flex;
  align-items: center;
  padding: 4px 12px;
  font-size: 12px;
  font-weight: 500;
  border-radius: 4px;
}

.status-open {
  background: rgba(82, 196, 26, 0.1);
  color: #52c41a;
}

.status-maintenance {
  background: rgba(250, 173, 20, 0.1);
  color: #faad14;
}

.status-booked {
  background: #e6f7ff;
  color: #1890ff;
}

.cell-date {
  display: flex;
  align-items: center;
  gap: 8px;
}

.cell-date svg {
  width: 14px;
  height: 14px;
  color: #8c8c8c;
}

.time-slot {
  display: inline-block;
  padding: 4px 10px;
  background: rgba(114, 46, 209, 0.08);
  color: #722ed1;
  font-size: 12px;
  font-weight: 500;
  border-radius: 4px;
}

.empty-row {
  background: #ffffff;
}

.empty-cell {
  padding: 48px 16px !important;
  text-align: center;
  color: #8c8c8c;
}

.empty-cell svg {
  width: 48px;
  height: 48px;
  margin-bottom: 12px;
  opacity: 0.5;
}

.empty-cell p {
  margin: 0;
  font-size: 14px;
}

.footer {
  background: #ffffff;
  border-top: 1px solid #f0f0f0;
  padding: 16px 24px;
  margin-top: auto;
}

.footer-content {
  max-width: 1400px;
  margin: 0 auto;
  text-align: center;
}

.footer-content p {
  font-size: 13px;
  color: #8c8c8c;
  margin: 0;
}

.toast-notification {
  position: fixed;
  top: 24px;
  right: 24px;
  z-index: 1000;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 20px;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  font-size: 14px;
  font-weight: 500;
  min-width: 280px;
}

.toast-notification .toast-icon {
  width: 20px;
  height: 20px;
  flex-shrink: 0;
}

.toast-notification .toast-icon svg {
  width: 100%;
  height: 100%;
}

.toast-notification .toast-message {
  flex: 1;
}

.toast-success {
  background: linear-gradient(135deg, #f6ffed 0%, #d9f7be 100%);
  border: 1px solid #b7eb8f;
  color: #389e0d;
}

.toast-success .toast-icon {
  color: #52c41a;
}

.toast-error {
  background: linear-gradient(135deg, #fff2f0 0%, #ffccc7 100%);
  border: 1px solid #ffa39e;
  color: #cf1322;
}

.toast-error .toast-icon {
  color: #ff4d4f;
}

.toast-warning {
  background: linear-gradient(135deg, #fffbe6 0%, #ffe58f 100%);
  border: 1px solid #ffd666;
  color: #d48806;
}

.toast-warning .toast-icon {
  color: #faad14;
}

.toast-enter-active,
.toast-leave-active {
  transition: all 0.3s ease;
}

.toast-enter-from {
  opacity: 0;
  transform: translateX(100%);
}

.toast-leave-to {
  opacity: 0;
  transform: translateX(100%);
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none !important;
  box-shadow: none !important;
}

.btn-spinner {
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

@media (max-width: 1200px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .forms-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .header-content {
    padding: 12px 16px;
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .main-content {
    padding: 16px;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .forms-grid {
    grid-template-columns: 1fr;
  }
  
  .form-row {
    grid-template-columns: 1fr;
  }
}
</style>
