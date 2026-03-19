# AI Agent Context - Elder Assistant System Design

## 1. Project Overview

This project is an **Elder Companion Assistant Web Application**, designed for elderly users (60+) to provide:

- Voice-based interaction
- Daily companionship
- Reminder management
- Emergency assistance

The system prioritizes:

- Simplicity
- Voice-first interaction
- Safety and emergency handling
- High reliability

---

## 2. System Architecture (Layered Design)

The backend follows a **layered + modular architecture (DDD Lite)**:

### Layers:

1. **Controller Layer**
   - პასუხისმგ HTTP / WebSocket requests
   - Input validation
   - No business logic

2. **Application Layer**
   - Core orchestration layer
   - Intent recognition & routing
   - Coordinates domain services

3. **Domain Layer**
   - Core business logic
   - Split into modules:
     - Chat Domain
     - Reminder Domain
     - Emergency Domain
     - User Domain

4. **Infrastructure Layer**
   - External dependencies
   - Database access
   - Redis
   - AI services (LLM, ASR, TTS)

---

## 3. Core Modules

### 3.1 Chat Module
- Multi-turn conversation
- Context management (Redis)
- LLM integration

### 3.2 Reminder Module
- NLP time parsing
- Task scheduling
- Execution tracking

### 3.3 Emergency Module (High Priority)
- Risk detection (rules + AI)
- State machine:
  - NORMAL
  - WARNING
  - EMERGENCY
- Notification trigger

### 3.4 User Module
- Basic user profile
- Emergency contacts

---

## 4. Data Storage Strategy

### MySQL (Persistent Data)
- Users
- Reminder tasks
- Emergency events
- Chat summaries

### Redis (Real-time Data)
- Chat context (short-term memory)
- Reminder queue (ZSet)
- Emergency state
- Rate limiting

---

## 5. Core Workflow

### Voice Interaction Flow

1. User speaks
2. Audio → ASR → text
3. Intent detection
4. Route to:
   - Chat
   - Reminder
   - Emergency
5. Generate response
6. TTS → audio output

---

### Emergency Flow

1. Detect high-risk input
2. Enter EMERGENCY state
3. Trigger:
   - Voice guidance
   - Contact notification
4. Persist event

---

## 6. Technology Stack

### Backend
- Java JDK 1.8
- Spring Boot
- Redis
- MySQL
- Optional: MongoDB

### Frontend
- Vue 3
- TypeScript
- Vite
- Mobile-first UI (PWA)

### Communication
- REST API
- WebSocket (real-time voice/chat)

### AI Integration
- LLM API (chat)
- ASR (speech-to-text)
- TTS (text-to-speech)

---

## 7. Design Principles

- Voice-first interaction
- Minimal UI complexity
- Emergency-first logic
- Decoupled architecture
- Replaceable AI services
- High fault tolerance

---

## 8. System Goals for AI Agent

The AI Agent should:

1. Prioritize **user safety over conversation**
2. Detect **emergency intent with high sensitivity**
3. Maintain **short conversational memory**
4. Provide **clear and simple responses**
5. Avoid complex instructions
6. Escalate when uncertainty is high

---

## 9. Future Extensions

- Emotion detection
- Personalized memory
- Wearable device integration
- Fall detection
- Microservices architecture split

---

## 10. Summary

This system is a:

> Voice-driven, safety-first, modular web application designed for elderly users, combining AI conversation, task reminders, and emergency response capabilities.
