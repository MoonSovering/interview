package com.interview.TaskManager.Dtos.Response;

import com.interview.TaskManager.Enum.TaskState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskResponseDto {

    private Long taskId;
    private String title;

    private String description;

    private LocalDate limitDate;

    private TaskState taskState;

}
