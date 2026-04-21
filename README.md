# 体育馆管理系统（Vue3 + Spring Boot，无数据库）

一个小体量前后端分离示例项目：
- 前端：Vue3 + Vite
- 后端：Spring Boot 3
- 数据存储：内存 List（重启后重置）

## 功能
- 仪表盘统计（场馆数、会员数、预约数、有效预约）
- 场馆管理（新增、列表）
- 会员管理（新增、列表）
- 预约管理（新增、列表）

## 目录结构
- `backend`：Spring Boot 后端
- `frontend`：Vue3 前端

## 启动方式

### 1) 启动后端
```bash
cd backend
mvn spring-boot:run
```
默认地址：`http://localhost:8080`

### 2) 启动前端
```bash
cd frontend
npm install
npm run dev
```
默认地址：`http://localhost:5173`

## API 简述
- `GET /api/dashboard`
- `GET /api/venues`，`POST /api/venues`
- `GET /api/members`，`POST /api/members`
- `GET /api/bookings`，`POST /api/bookings`

## 说明
- 本项目按你的要求不接入数据库，数据在后端内存中维护。
- 若要持久化，可后续接入 MySQL/PostgreSQL + JPA。
