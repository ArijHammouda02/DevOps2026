# How to Run the DevOps Project

This guide shows you how to run the full-stack Task Manager application on your own.

## Prerequisites

Before running the project, make sure you have:

1. **Java 21+** installed (you have Java 25 ✓)
2. **Node.js and npm** installed (you have Node 22 ✓)
3. **PostgreSQL** database running with:
   - Database name: `devops_db`
   - Username: `postgres`
   - Password: `password`
   - Port: `5432`

## Quick Start

### Step 1: Start the Backend

Open a terminal in the `devops_backend` folder and run:

```bash
cd devops_backend
mvn spring-boot:run
```

**Alternative**: Double-click `start-backend.bat` in the `devops_backend` folder.

**Or use your IDE**:
- Open the project in IntelliJ IDEA, Eclipse, or VS Code
- Find `DevOpsApplication.java` in `src/main/java/com/example/DevOps/`
- Right-click and select **Run**

The backend will start on `http://localhost:8080`

### Step 2: Start the Frontend

Open a **new** terminal in the `devops_front` folder and run:

```bash
cd devops_front
npm install
npm start
```

The frontend will start on `http://localhost:4200`

### Step 3: Use the Application

1. Open your browser and go to `http://localhost:4200`
2. Add tasks using the input field
3. Delete tasks with the delete button
4. All tasks are saved to PostgreSQL

## Stopping the Project

- **Frontend**: Press `Ctrl+C` in the frontend terminal
- **Backend**: Press `Ctrl+C` in the backend terminal

## Troubleshooting

### Backend won't start
- Make sure PostgreSQL is running
- Verify the database `devops_db` exists
- Check that port 8080 is not in use

### Frontend won't start
- Run `npm install` first
- Check that port 4200 is not in use
- Clear npm cache: `npm cache clean --force`

### Can't connect to backend
- Ensure both frontend and backend are running
- Check the browser console for errors
- Verify the backend is accessible at `http://localhost:8080/api/tasks`

## Project Structure

```
DevOps2026/
├── devops_backend/          # Spring Boot backend
│   ├── src/
│   │   └── main/
│   │       ├── java/        # Java source code
│   │       └── resources/   # application.properties
│   ├── pom.xml             # Maven dependencies
│   └── start-backend.bat   # Quick start script
│
└── devops_front/           # Angular frontend
    ├── src/
    │   ├── app/            # Angular components
    │   └── main.ts         # Application entry point
    └── package.json        # npm dependencies
```

## API Endpoints

- `GET /api/tasks` - Get all tasks
- `POST /api/tasks` - Create a new task
- `DELETE /api/tasks/{id}` - Delete a task

## Technologies Used

- **Backend**: Spring Boot 3.4.12, Java 21, PostgreSQL
- **Frontend**: Angular 19, TypeScript, RxJS
- **Database**: PostgreSQL
