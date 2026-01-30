# Running Tests for DevOps Backend

This guide shows you how to run the unit tests for the service layer.

## Test Coverage

The `TaskServiceTest` class includes tests for:

- ✅ Getting all tasks (with data and empty)
- ✅ Creating new tasks (incomplete and completed)
- ✅ Deleting tasks (existing and non-existent)
- ✅ Verifying repository interactions

## How to Run Tests

### Option 1: Using Maven (Command Line)

**Run all tests:**
```bash
cd devops_backend
mvn test
```

**Run only service tests:**
```bash
cd devops_backend
mvn test -Dtest=TaskServiceTest
```

**Run tests with detailed output:**
```bash
cd devops_backend
mvn test -Dtest=TaskServiceTest -X
```

### Option 2: Using the Batch Script

I've created a convenient script for you:

```bash
cd devops_backend
run-tests.bat
```

### Option 3: Using Your IDE

**IntelliJ IDEA:**
1. Open `TaskServiceTest.java`
2. Right-click on the class name or test method
3. Select "Run 'TaskServiceTest'" or "Run 'testMethodName()'"

**Eclipse:**
1. Open `TaskServiceTest.java`
2. Right-click on the file
3. Select "Run As" → "JUnit Test"

**VS Code:**
1. Install the "Test Runner for Java" extension
2. Open `TaskServiceTest.java`
3. Click the "Run Test" button that appears above each test method

## Understanding Test Results

### Successful Test Output
```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.DevOps.service.TaskServiceTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] BUILD SUCCESS
```

### Test Breakdown

1. **testGetAllTasks** - Verifies that all tasks are retrieved correctly
2. **testGetAllTasksEmpty** - Ensures empty list is returned when no tasks exist
3. **testCreateTask** - Tests task creation with default (incomplete) status
4. **testCreateCompletedTask** - Tests creating a completed task
5. **testDeleteTask** - Verifies task deletion works correctly
6. **testDeleteNonExistentTask** - Ensures no errors when deleting non-existent tasks
7. **testRepositoryInteractions** - Validates all repository methods are called properly

## Test Technologies Used

- **JUnit 5** - Testing framework
- **Mockito** - Mocking framework for isolating the service layer
- **Spring Boot Test** - Testing utilities

## Continuous Testing

To run tests automatically on file changes:
```bash
cd devops_backend
mvn test -Dtest=TaskServiceTest -Dsurefire.rerunFailingTestsCount=2
```

## Troubleshooting

**Tests fail to compile:**
- Ensure you're in the `devops_backend` directory
- Run `mvn clean compile` first

**Tests fail to run:**
- Check that all dependencies are downloaded: `mvn dependency:resolve`
- Verify Java version: `java -version` (should be 21+)

**Specific test fails:**
- Read the error message carefully
- Check the "Arrange-Act-Assert" pattern in the test
- Verify mock setup matches the service implementation
