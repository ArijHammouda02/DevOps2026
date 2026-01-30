# Testing the API with Postman

This guide shows you how to test your DevOps Task Manager API using Postman.

## Prerequisites

1. **Download Postman**: Get it from [postman.com/downloads](https://www.postman.com/downloads/)
2. **Start the Backend**: Make sure your Spring Boot backend is running on `http://localhost:8080`

## Quick Start - Import the Collection

I've created a ready-to-use Postman collection for you!

### Method 1: Import the Collection File

1. Open Postman
2. Click **Import** (top left)
3. Click **Upload Files**
4. Select `DevOps_API.postman_collection.json` from the `devops_backend` folder
5. Click **Import**

You'll now have all API endpoints ready to test!

### Method 2: Manual Setup

If you prefer to create requests manually, follow the instructions below.

---

## API Endpoints

### 1. Get All Tasks

**Method:** `GET`  
**URL:** `http://localhost:8080/api/tasks`  
**Description:** Retrieves all tasks from the database

**Steps in Postman:**
1. Create a new request
2. Set method to **GET**
3. Enter URL: `http://localhost:8080/api/tasks`
4. Click **Send**

**Expected Response (200 OK):**
```json
[
    {
        "id": 1,
        "title": "Buy groceries",
        "completed": false
    },
    {
        "id": 2,
        "title": "Finish homework",
        "completed": true
    }
]
```

**Empty Response (when no tasks exist):**
```json
[]
```

---

### 2. Create a New Task

**Method:** `POST`  
**URL:** `http://localhost:8080/api/tasks`  
**Description:** Creates a new task

**Steps in Postman:**
1. Create a new request
2. Set method to **POST**
3. Enter URL: `http://localhost:8080/api/tasks`
4. Go to **Body** tab
5. Select **raw** and choose **JSON** from the dropdown
6. Enter the following JSON:

```json
{
    "title": "Buy groceries",
    "completed": false
}
```

7. Click **Send**

**Expected Response (200 OK):**
```json
{
    "id": 1,
    "title": "Buy groceries",
    "completed": false
}
```

**More Examples:**

Create a completed task:
```json
{
    "title": "Already done task",
    "completed": true
}
```

Create a task with only title (completed defaults to false):
```json
{
    "title": "Simple task"
}
```

---

### 3. Delete a Task

**Method:** `DELETE`  
**URL:** `http://localhost:8080/api/tasks/{id}`  
**Description:** Deletes a task by its ID

**Steps in Postman:**
1. Create a new request
2. Set method to **DELETE**
3. Enter URL: `http://localhost:8080/api/tasks/1` (replace `1` with actual task ID)
4. Click **Send**

**Expected Response (200 OK):**
No content (empty response body)

**Note:** To find the task ID, first call the GET endpoint to see all tasks and their IDs.

---

## Testing Workflow

Here's a recommended testing sequence:

### Step 1: Check Initial State
```
GET http://localhost:8080/api/tasks
```
Should return an empty array `[]` if database is empty.

### Step 2: Create First Task
```
POST http://localhost:8080/api/tasks
Body: {"title": "Task 1", "completed": false}
```
Note the `id` in the response (e.g., `1`).

### Step 3: Create Second Task
```
POST http://localhost:8080/api/tasks
Body: {"title": "Task 2", "completed": true}
```
Note the `id` in the response (e.g., `2`).

### Step 4: Verify Tasks Were Created
```
GET http://localhost:8080/api/tasks
```
Should return both tasks.

### Step 5: Delete a Task
```
DELETE http://localhost:8080/api/tasks/1
```

### Step 6: Verify Deletion
```
GET http://localhost:8080/api/tasks
```
Should only show the remaining task.

---

## Common Issues and Solutions

### Issue: Connection Refused
**Error:** `Could not get any response`  
**Solution:** 
- Make sure the backend is running: `cd devops_backend && mvn spring-boot:run`
- Check the backend is on port 8080
- Verify no firewall is blocking the connection

### Issue: 404 Not Found
**Error:** `404 Not Found`  
**Solution:**
- Check the URL is exactly: `http://localhost:8080/api/tasks`
- Ensure the backend started successfully (check console for errors)

### Issue: 500 Internal Server Error
**Error:** `500 Internal Server Error`  
**Solution:**
- Check PostgreSQL is running
- Verify database `devops_db` exists
- Check backend console logs for the actual error

### Issue: Invalid JSON
**Error:** `400 Bad Request`  
**Solution:**
- Ensure Content-Type header is set to `application/json`
- Validate your JSON syntax (use a JSON validator)
- Check for missing quotes or commas

---

## Advanced Postman Features

### Save Requests in a Collection
1. Click **Save** after creating a request
2. Create a new collection called "DevOps API"
3. Save all your requests there for easy access

### Use Environment Variables
1. Create an environment called "Local"
2. Add variable: `base_url` = `http://localhost:8080`
3. Use in requests: `{{base_url}}/api/tasks`

### Test Scripts
Add this to the **Tests** tab to automatically verify responses:

```javascript
// For GET All Tasks
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Response is an array", function () {
    pm.expect(pm.response.json()).to.be.an('array');
});
```

```javascript
// For POST Create Task
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Task has an ID", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData).to.have.property('id');
});
```

---

## Testing with CORS

Your API has CORS enabled for `http://localhost:4200`. If you want to test from other origins:

1. The Postman desktop app bypasses CORS (recommended for testing)
2. Or update `TaskController.java` to allow all origins during development:
   ```java
   @CrossOrigin(origins = "*")
   ```

---

## Next Steps

- Import the provided collection for instant testing
- Create a Postman environment for different servers (local, staging, production)
- Add automated tests to verify API behavior
- Export and share the collection with your team

For more Postman tutorials, visit: [learning.postman.com](https://learning.postman.com/)
