package com.brenda.gestortareas.repositories;

import com.brenda.gestortareas.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class TaskRepository {
  private Map<Integer, Task> tasks = new HashMap<>();
  private AtomicInteger idGenerator = new AtomicInteger(0);

  public Task save(Task task) {
    int id = idGenerator.incrementAndGet();
    task.setId(id);
    tasks.put(id, task);
    return task;
  }

  public Task update(Task task) {
    tasks.put(task.getId(), task);
    return task;
  }

  public Task findById(Integer id) {
    return tasks.get(id);
  }

  public List<Task> findAll() {
    return new ArrayList<>(tasks.values());
  }

  public void deleteById(Integer id) {
    tasks.remove(id);
  }
}

