CREATE DATABASE IF NOT EXISTS anxinban
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE anxinban;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS emergency_notifications;
DROP TABLE IF EXISTS emergency_events;
DROP TABLE IF EXISTS reminder_execution_logs;
DROP TABLE IF EXISTS reminder_tasks;
DROP TABLE IF EXISTS chat_summaries;
DROP TABLE IF EXISTS chat_sessions;
DROP TABLE IF EXISTS emergency_contacts;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  user_no VARCHAR(32) NOT NULL COMMENT '用户编号',
  name VARCHAR(50) NOT NULL COMMENT '真实姓名',
  preferred_name VARCHAR(50) DEFAULT NULL COMMENT '偏好称呼',
  gender VARCHAR(10) DEFAULT NULL COMMENT '性别',
  birth_date DATE DEFAULT NULL COMMENT '出生日期',
  phone VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  address VARCHAR(255) DEFAULT NULL COMMENT '家庭住址',
  medical_notes VARCHAR(500) DEFAULT NULL COMMENT '健康备注',
  emergency_state VARCHAR(20) NOT NULL DEFAULT 'NORMAL' COMMENT '当前安全状态',
  status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' COMMENT '账号状态',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_users_user_no (user_no),
  KEY idx_users_phone (phone),
  KEY idx_users_state (emergency_state)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='老人用户基础档案';

CREATE TABLE emergency_contacts (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  user_id BIGINT NOT NULL COMMENT '所属用户ID',
  name VARCHAR(50) NOT NULL COMMENT '联系人姓名',
  relation_type VARCHAR(30) NOT NULL COMMENT '关系类型',
  phone VARCHAR(20) NOT NULL COMMENT '联系电话',
  priority_level TINYINT NOT NULL DEFAULT 1 COMMENT '通知优先级，越小越优先',
  is_primary TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否为主联系人',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  KEY idx_contacts_user_priority (user_id, priority_level),
  CONSTRAINT fk_contacts_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='紧急联系人';

CREATE TABLE chat_sessions (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  user_id BIGINT NOT NULL COMMENT '用户ID',
  session_no VARCHAR(32) NOT NULL COMMENT '会话编号',
  channel VARCHAR(20) NOT NULL DEFAULT 'VOICE' COMMENT '会话渠道：VOICE/TEXT',
  started_at DATETIME NOT NULL COMMENT '开始时间',
  ended_at DATETIME DEFAULT NULL COMMENT '结束时间',
  last_message_at DATETIME DEFAULT NULL COMMENT '最后消息时间',
  summary_status VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT '摘要状态',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_chat_sessions_no (session_no),
  KEY idx_chat_sessions_user_time (user_id, started_at),
  CONSTRAINT fk_chat_sessions_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会话主表';

CREATE TABLE chat_summaries (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  session_id BIGINT NOT NULL COMMENT '会话ID',
  user_id BIGINT NOT NULL COMMENT '用户ID',
  summary_date DATE NOT NULL COMMENT '摘要日期',
  summary_text TEXT NOT NULL COMMENT '摘要内容',
  emotion_tag VARCHAR(30) DEFAULT NULL COMMENT '情绪标签',
  risk_level VARCHAR(20) NOT NULL DEFAULT 'NORMAL' COMMENT '风险等级',
  next_action VARCHAR(255) DEFAULT NULL COMMENT '建议动作',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  KEY idx_chat_summaries_user_date (user_id, summary_date),
  KEY idx_chat_summaries_session (session_id),
  CONSTRAINT fk_chat_summaries_session FOREIGN KEY (session_id) REFERENCES chat_sessions (id),
  CONSTRAINT fk_chat_summaries_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会话摘要';

CREATE TABLE reminder_tasks (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  user_id BIGINT NOT NULL COMMENT '用户ID',
  title VARCHAR(100) NOT NULL COMMENT '提醒标题',
  content VARCHAR(255) NOT NULL COMMENT '提醒内容',
  reminder_type VARCHAR(30) NOT NULL DEFAULT 'MEDICATION' COMMENT '提醒类型',
  remind_at DATETIME NOT NULL COMMENT '首次提醒时间',
  recurrence_rule VARCHAR(100) DEFAULT NULL COMMENT '重复规则',
  reminder_channel VARCHAR(20) NOT NULL DEFAULT 'VOICE' COMMENT '提醒渠道',
  status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' COMMENT '任务状态',
  source_text VARCHAR(255) DEFAULT NULL COMMENT '原始语音/文本',
  parsed_time_text VARCHAR(100) DEFAULT NULL COMMENT '解析后的时间表达',
  last_triggered_at DATETIME DEFAULT NULL COMMENT '最近触发时间',
  next_trigger_at DATETIME DEFAULT NULL COMMENT '下一次触发时间',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  KEY idx_reminder_tasks_user_status (user_id, status),
  KEY idx_reminder_tasks_next_trigger (next_trigger_at),
  CONSTRAINT fk_reminder_tasks_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提醒任务';

CREATE TABLE reminder_execution_logs (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  reminder_task_id BIGINT NOT NULL COMMENT '提醒任务ID',
  user_id BIGINT NOT NULL COMMENT '用户ID',
  execute_time DATETIME NOT NULL COMMENT '执行时间',
  execution_status VARCHAR(20) NOT NULL DEFAULT 'SUCCESS' COMMENT '执行状态',
  delivery_channel VARCHAR(20) NOT NULL DEFAULT 'VOICE' COMMENT '送达渠道',
  result_message VARCHAR(255) DEFAULT NULL COMMENT '执行结果描述',
  acknowledged TINYINT(1) NOT NULL DEFAULT 0 COMMENT '用户是否确认',
  acknowledged_at DATETIME DEFAULT NULL COMMENT '用户确认时间',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id),
  KEY idx_execution_logs_task_time (reminder_task_id, execute_time),
  KEY idx_execution_logs_user_time (user_id, execute_time),
  CONSTRAINT fk_execution_logs_task FOREIGN KEY (reminder_task_id) REFERENCES reminder_tasks (id),
  CONSTRAINT fk_execution_logs_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提醒执行日志';

CREATE TABLE emergency_events (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  user_id BIGINT NOT NULL COMMENT '用户ID',
  event_no VARCHAR(32) NOT NULL COMMENT '事件编号',
  trigger_source VARCHAR(20) NOT NULL DEFAULT 'VOICE' COMMENT '触发来源',
  trigger_text VARCHAR(500) NOT NULL COMMENT '触发内容',
  detected_level VARCHAR(20) NOT NULL COMMENT '检测等级',
  current_state VARCHAR(20) NOT NULL COMMENT '当前状态机状态',
  confidence_score DECIMAL(5,2) DEFAULT NULL COMMENT '检测置信度',
  handling_status VARCHAR(20) NOT NULL DEFAULT 'OPEN' COMMENT '处理状态',
  voice_guidance_text VARCHAR(255) DEFAULT NULL COMMENT '语音指导文案',
  event_time DATETIME NOT NULL COMMENT '事件发生时间',
  resolved_at DATETIME DEFAULT NULL COMMENT '事件解除时间',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_emergency_events_no (event_no),
  KEY idx_emergency_events_user_time (user_id, event_time),
  KEY idx_emergency_events_state (current_state, handling_status),
  CONSTRAINT fk_emergency_events_user FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='紧急事件';

CREATE TABLE emergency_notifications (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  emergency_event_id BIGINT NOT NULL COMMENT '紧急事件ID',
  contact_id BIGINT NOT NULL COMMENT '联系人ID',
  notify_channel VARCHAR(20) NOT NULL DEFAULT 'SMS' COMMENT '通知渠道',
  notify_status VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT '通知状态',
  notified_at DATETIME DEFAULT NULL COMMENT '通知时间',
  response_text VARCHAR(255) DEFAULT NULL COMMENT '联系人反馈',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id),
  KEY idx_emergency_notifications_event (emergency_event_id),
  KEY idx_emergency_notifications_contact (contact_id),
  CONSTRAINT fk_emergency_notifications_event FOREIGN KEY (emergency_event_id) REFERENCES emergency_events (id),
  CONSTRAINT fk_emergency_notifications_contact FOREIGN KEY (contact_id) REFERENCES emergency_contacts (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='紧急通知记录';

INSERT INTO users (
  id, user_no, name, preferred_name, gender, birth_date, phone, address, medical_notes, emergency_state, status
) VALUES
  (1, 'USR202603190001', '李秀兰', '兰姨', '女', '1952-05-16', '13800001111', '上海市浦东新区安心路18号', '高血压，需按时服药', 'NORMAL', 'ACTIVE');

INSERT INTO emergency_contacts (
  id, user_id, name, relation_type, phone, priority_level, is_primary
) VALUES
  (1, 1, '王建国', '儿子', '13900001111', 1, 1),
  (2, 1, '周敏', '社区网格员', '13700002222', 2, 0);

INSERT INTO chat_sessions (
  id, user_id, session_no, channel, started_at, ended_at, last_message_at, summary_status
) VALUES
  (1, 1, 'CHAT202603190001', 'VOICE', '2026-03-19 08:00:00', '2026-03-19 08:10:00', '2026-03-19 08:10:00', 'DONE');

INSERT INTO chat_summaries (
  id, session_id, user_id, summary_date, summary_text, emotion_tag, risk_level, next_action
) VALUES
  (1, 1, 1, '2026-03-19', '用户表示昨晚睡眠一般，已提醒其早餐后测量血压并按时服药。', '平稳', 'NORMAL', '上午十点再次问候并确认服药情况');

INSERT INTO reminder_tasks (
  id, user_id, title, content, reminder_type, remind_at, recurrence_rule, reminder_channel, status, source_text, parsed_time_text, last_triggered_at, next_trigger_at
) VALUES
  (1, 1, '早晨服药提醒', '请在早餐后服用降压药。', 'MEDICATION', '2026-03-19 08:30:00', 'FREQ=DAILY;BYHOUR=8;BYMINUTE=30', 'VOICE', 'ACTIVE', '每天早上八点半提醒我吃药', '每天 08:30', '2026-03-19 08:30:00', '2026-03-20 08:30:00'),
  (2, 1, '散步提醒', '下午四点到楼下散步二十分钟。', 'HEALTH', '2026-03-19 16:00:00', 'FREQ=DAILY;BYHOUR=16;BYMINUTE=0', 'VOICE', 'ACTIVE', '每天下午四点提醒我出去走走', '每天 16:00', NULL, '2026-03-19 16:00:00');

INSERT INTO reminder_execution_logs (
  id, reminder_task_id, user_id, execute_time, execution_status, delivery_channel, result_message, acknowledged, acknowledged_at
) VALUES
  (1, 1, 1, '2026-03-19 08:30:00', 'SUCCESS', 'VOICE', '语音提醒已播报，用户回复“知道了”。', 1, '2026-03-19 08:31:00');

INSERT INTO emergency_events (
  id, user_id, event_no, trigger_source, trigger_text, detected_level, current_state, confidence_score, handling_status, voice_guidance_text, event_time, resolved_at
) VALUES
  (1, 1, 'EMG202603190001', 'VOICE', '我现在有点胸闷，想坐一下。', 'WARNING', 'WARNING', 82.50, 'FOLLOWING_UP', '请先坐下深呼吸，如果加重我会立刻联系家属。', '2026-03-19 09:20:00', NULL);

INSERT INTO emergency_notifications (
  id, emergency_event_id, contact_id, notify_channel, notify_status, notified_at, response_text
) VALUES
  (1, 1, 1, 'SMS', 'SENT', '2026-03-19 09:22:00', '已收到，十分钟内回电确认情况');

SET FOREIGN_KEY_CHECKS = 1;
