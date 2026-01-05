package com.brenda.gestortareas.services;

import com.brenda.gestortareas.dto.CreateTaskRequest;
import com.brenda.gestortareas.dto.TaskResponse;
import com.brenda.gestortareas.dto.UpdateTaskRequest;
import com.brenda.gestortareas.enums.Priority;
import com.brenda.gestortareas.exceptions.ResourceNotFoundException;
import com.brenda.gestortareas.model.Task;
import com.brenda.gestortareas.repositories.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {
  private final TaskRepository taskRepository;

  public TaskService(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
  }

  public TaskResponse createTask(CreateTaskRequest request) {
    LocalDateTime now = LocalDateTime.now();

    Task task = Task.builder()
        .title(request.getTitle())
        .description(request.getDescription())
        .completed(false)
        .createdAt(now)
        .updatedAt(now)
        .dueDate(request.getDueDate())
        .priority(request.getPriority() != null ? request.getPriority() : Priority.MEDIUM)
        .build();

    Task saved = taskRepository.save(task);
    return toResponse(saved);
  }

  public List<TaskResponse> getAllTasks() {
    return taskRepository.findAll()
        .stream()
        .map(this::toResponse)
        .toList();
  }

  public TaskResponse getTaskById(Integer id) {
    Task task = getTaskOrThrow(id);
    return toResponse(task);
  }

  public TaskResponse updateTask(Integer id, UpdateTaskRequest request) {
    Task existing = getTaskOrThrow(id);

    existing.setTitle(request.getTitle());
    existing.setDescription(request.getDescription());
    existing.setCompleted(request.getCompleted());
    existing.setDueDate(request.getDueDate());

    if (request.getPriority() != null){
      existing.setPriority(request.getPriority());
    }

    existing.setUpdatedAt(LocalDateTime.now());

    Task updated = taskRepository.update(existing);
    return toResponse(updated);
  }

  public void deleteTask(Integer id) {
    getTaskOrThrow(id);
    taskRepository.deleteById(id);
  }

  private Task getTaskOrThrow(Integer id) {
    Task task = taskRepository.findById(id);

    if (task == null){
      throw new ResourceNotFoundException("Task not found with id: " + id);
    }

    return task;
  }

  private TaskResponse toResponse(Task task) {
    return TaskResponse.builder()
        .id(task.getId())
        .title(task.getTitle())
        .description(task.getDescription())
        .completed(task.isCompleted())
        .createdAt(task.getCreatedAt())
        .updatedAt(task.getUpdatedAt())
        .dueDate(task.getDueDate())
        .priority(task.getPriority())
        .build();
  }
}
