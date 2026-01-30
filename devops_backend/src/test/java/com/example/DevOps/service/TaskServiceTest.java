package com.example.DevOps.service;

import com.example.DevOps.model.Task;
import com.example.DevOps.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("TaskService Tests")
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Should return all tasks when getAllTasks is called")
    void testGetAllTasks() {
        // Arrange
        Task task1 = new Task("Buy groceries", false);
        task1.setId(1L);

        Task task2 = new Task("Finish homework", false);
        task2.setId(2L);

        List<Task> expectedTasks = Arrays.asList(task1, task2);
        when(taskRepository.findAll()).thenReturn(expectedTasks);

        // Act
        List<Task> actualTasks = taskService.getAllTasks();

        // Assert
        assertNotNull(actualTasks);
        assertEquals(2, actualTasks.size());
        assertEquals("Buy groceries", actualTasks.get(0).getTitle());
        assertEquals("Finish homework", actualTasks.get(1).getTitle());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return empty list when no tasks exist")
    void testGetAllTasksEmpty() {
        // Arrange
        when(taskRepository.findAll()).thenReturn(Arrays.asList());

        // Act
        List<Task> actualTasks = taskService.getAllTasks();

        // Assert
        assertNotNull(actualTasks);
        assertTrue(actualTasks.isEmpty());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should create and return task when createTask is called")
    void testCreateTask() {
        // Arrange
        Task newTask = new Task("Write tests", false);
        Task savedTask = new Task("Write tests", false);
        savedTask.setId(1L);

        when(taskRepository.save(newTask)).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(newTask);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Write tests", result.getTitle());
        assertFalse(result.isCompleted());
        verify(taskRepository, times(1)).save(newTask);
    }

    @Test
    @DisplayName("Should create task with completed status")
    void testCreateCompletedTask() {
        // Arrange
        Task completedTask = new Task("Already done", true);
        Task savedTask = new Task("Already done", true);
        savedTask.setId(5L);

        when(taskRepository.save(completedTask)).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(completedTask);

        // Assert
        assertNotNull(result);
        assertEquals(5L, result.getId());
        assertTrue(result.isCompleted());
        verify(taskRepository, times(1)).save(completedTask);
    }

    @Test
    @DisplayName("Should delete task when deleteTask is called with valid ID")
    void testDeleteTask() {
        // Arrange
        Long taskId = 1L;
        doNothing().when(taskRepository).deleteById(taskId);

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository, times(1)).deleteById(taskId);
    }

    @Test
    @DisplayName("Should handle deletion of non-existent task")
    void testDeleteNonExistentTask() {
        // Arrange
        Long nonExistentId = 999L;
        doNothing().when(taskRepository).deleteById(nonExistentId);

        // Act & Assert
        assertDoesNotThrow(() -> taskService.deleteTask(nonExistentId));
        verify(taskRepository, times(1)).deleteById(nonExistentId);
    }

    @Test
    @DisplayName("Should verify repository is called for each service method")
    void testRepositoryInteractions() {
        // Arrange
        Task task = new Task("Test task", false);
        when(taskRepository.save(any(Task.class))).thenReturn(task);
        when(taskRepository.findAll()).thenReturn(Arrays.asList(task));

        // Act
        taskService.createTask(task);
        taskService.getAllTasks();
        taskService.deleteTask(1L);

        // Assert
        verify(taskRepository, times(1)).save(any(Task.class));
        verify(taskRepository, times(1)).findAll();
        verify(taskRepository, times(1)).deleteById(1L);
    }
}
