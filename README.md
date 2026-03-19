# 安心伴

`安心伴` 是一个面向老年用户的语音优先、安全优先陪伴系统基础工程，当前目录已经按需求拆出了数据库脚本、Spring Boot 后端骨架和 Vue 3 前端骨架。

## 目录结构

- `sql/`：MySQL 初始化脚本
- `backend/`：Spring Boot 后端基础分层架构
- `frontend/`：Vue 3 + TypeScript + Vite 移动端骨架

## 后端说明

后端按 `Controller -> Application -> Domain -> Infrastructure` 组织：

- `controller`：暴露用户、提醒、紧急事件、聊天摘要等基础接口
- `application/service`：负责业务编排
- `domain`：按 `chat / reminder / emergency / user` 模块划分领域模型
- `infrastructure/repository`：先使用内存仓储占位，后续可平滑切换到 MySQL / Redis 实现

## 前端说明

前端提供了移动端首页、提醒、紧急、个人档案四个基础页面，默认通过 `/api` 调用后端接口；当后端未启动时，页面会自动显示本地兜底数据，方便先做界面联调。

## 数据库说明

初始化脚本见 `sql/init.sql`，已经覆盖：

- 老人用户档案
- 紧急联系人
- 会话主表与摘要
- 提醒任务与执行日志
- 紧急事件与通知记录

## 启动方式

后端：

- 建议在 IDEA 中直接打开 `AnxinCare/pom.xml`，或导入 `backend/pom.xml` 为 Maven 模块
- 命令行进入 `backend/`
- 使用 Maven 启动 Spring Boot 应用

前端：

- 进入 `frontend/`
- 执行 `npm install`
- 执行 `npm run dev`

## IDEA 导入说明

- 如果出现 `Java file is located outside of the module source root`，通常是因为 IDEA 把当前目录当成普通文件夹打开了
- 现在根目录已补充 `AnxinCare/pom.xml` 聚合工程，优先用 Maven 项目方式重新导入
- 若仍未恢复，可在 IDEA 中右键 `backend/src/main/java`，选择 `Mark Directory as -> Sources Root`

## 当前骨架边界

- 数据库表和初始化 SQL 已按 MySQL 落地
- 后端接口已经按分层结构搭好，但仓储层当前先使用内存实现做占位，方便你先联调页面
- 后续如果要切 MySQL / Redis，只需要替换 `infrastructure/repository` 中的实现即可
