package com.brenda.gestortareas.model;

import com.brenda.gestortareas.enums.Priority;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

  private Integer id;

  private String title;

  private String description;

  private  boolean completed;

  private LocalDateTime createdAt;

  private LocalDateTime updatedAt;

  private LocalDateTime dueDate;

  private Priority priority;

}
