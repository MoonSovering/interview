package com.interview.TaskManager.Dtos.Request;

import com.interview.TaskManager.Enum.TaskState;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChangeTaskStateDto {
    @NotNull
    private Long taskId;

    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String title;

    @Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
    private String description;

    @Future(message = "La fecha límite debe ser futura")
    private LocalDate limitDate;

    private TaskState taskState;


    private Long userId;
}
