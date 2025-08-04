package com.interview.TaskManager.Dtos.Request;

import com.interview.TaskManager.Enum.State;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class ChangeTaskStateDto {

    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String title;

    @Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
    private String description;

    @Future(message = "La fecha límite debe ser futura")
    private LocalDate limitDate;

    private State state;


    private Long userId;
}
