# Quick Postman Testing Reference

## 🚀 Quick Start

1. **Download Postman**: [postman.com/downloads](https://www.postman.com/downloads/)
2. **Start Backend**: Run `start-backend.bat` in `devops_backend` folder
3. **Import Collection**: In Postman, click Import → Upload `DevOps_API.postman_collection.json`

## 📋 API Endpoints Summary

| Method | Endpoint | Purpose | Body Required |
|--------|----------|---------|---------------|
| GET | `/api/tasks` | Get all tasks | No |
| POST | `/api/tasks` | Create new task | Yes |
| DELETE | `/api/tasks/{id}` | Delete task by ID | No |

## 🧪 Quick Test Sequence

### 1️⃣ Get All Tasks (Initially Empty)
```
GET http://localhost:8080/api/tasks
```
**Response:** `[]`

### 2️⃣ Create Your First Task
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
    "title": "Buy groceries",
    "completed": false
}
```
**Response:** 
```json
{
    "id": 1,
    "title": "Buy groceries",
    "completed": false
}
```

### 3️⃣ Create Another Task
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
    "title": "Finish homework",
    "completed": true
}
```

### 4️⃣ Get All Tasks Again
```
GET http://localhost:8080/api/tasks
```
**Response:** Array with 2 tasks

### 5️⃣ Delete a Task
```
DELETE http://localhost:8080/api/tasks/1
```
**Response:** Empty (200 OK)

### 6️⃣ Verify Deletion
```
GET http://localhost:8080/api/tasks
```
**Response:** Array with 1 task remaining

## 🔧 Common Request Examples

### Create Simple Task
```json
{
    "title": "Learn Spring Boot"
}
```

### Create Completed Task
```json
{
    "title": "Already finished",
    "completed": true
}
```

### Create Multiple Tasks (run POST multiple times)
```json
{"title": "Task 1", "completed": false}
{"title": "Task 2", "completed": false}
{"title": "Task 3", "completed": true}
```

## ⚠️ Troubleshooting

| Error | Solution |
|-------|----------|
| Connection refused | Start backend: `cd devops_backend && mvn spring-boot:run` |
| 404 Not Found | Check URL is `http://localhost:8080/api/tasks` |
| 500 Server Error | Ensure PostgreSQL is running with `devops_db` database |
| Invalid JSON | Set Content-Type to `application/json` |

## 📖 Full Documentation

See [POSTMAN_TESTING.md](POSTMAN_TESTING.md) for detailed instructions and advanced features.

## 🎯 Base URL

```
http://localhost:8080
```

All endpoints start with `/api/tasks`
