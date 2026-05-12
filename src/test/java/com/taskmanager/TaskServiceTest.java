package com.taskmanager;

import com.taskmanager.entity.Task;
import com.taskmanager.exception.TaskNotFoundException;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void listAll_returnsAllTasks() {
        Task t1 = new Task("Fix bug", "Critical bug", "TODO");
        Task t2 = new Task("Write tests", "Unit tests", "IN_PROGRESS");
        when(taskRepository.findAll()).thenReturn(List.of(t1, t2));

        List<Task> result = taskService.listAll();

        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void getById_returnsTask_whenFound() {
        Task task = new Task("Deploy app", "Deploy to staging", "TODO");
        task.setId(1L);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.getById(1L);

        assertNotNull(result);
        assertEquals("Deploy app", result.getTitle());
        verify(taskRepository).findById(1L);
    }

    @Test
    void getById_throwsTaskNotFoundException_whenNotFound() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.getById(99L));
        verify(taskRepository).findById(99L);
    }
}
