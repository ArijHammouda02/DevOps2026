# Quick Start Guide

## Running the Project

### Option 1: Using Batch Scripts (Easiest)

1. **Start Backend**: Double-click `devops_backend/start-backend.bat`
2. **Start Frontend**: Double-click `start-frontend.bat`
3. **Open App**: Go to http://localhost:4200

### Option 2: Using Command Line

**Terminal 1 - Backend:**
```bash
cd devops_backend
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd devops_front
npm start
```

## Stopping the Project

Press `Ctrl+C` in each terminal window.

## Prerequisites

- ✅ Java 21+ (you have Java 25)
- ✅ Node.js (you have Node 22)
- ⚠️ PostgreSQL running with database `devops_db`

## Troubleshooting

**Backend won't start?**
- Check PostgreSQL is running
- Verify database `devops_db` exists

**Frontend won't start?**
- Run `npm install` in devops_front folder first

For detailed instructions, see [README.md](README.md)
