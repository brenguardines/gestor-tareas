package com.brenda.gestortareas.dto;

import com.brenda.gestortareas.enums.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTaskRequest {
  @NotBlank
  @Size(max = 100)
  private String title;

  @Size(max = 500)
  private String description;

  @NotNull
  private Boolean completed;

  private LocalDateTime dueDate;

  private Priority priority;
}
