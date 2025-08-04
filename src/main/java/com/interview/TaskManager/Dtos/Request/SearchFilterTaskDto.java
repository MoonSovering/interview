package com.interview.TaskManager.Dtos.Request;

import com.interview.TaskManager.Enum.TaskState;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;

import java.time.LocalDateTime;
@Getter
public class SearchFilterTaskDto {

    @Enumerated(EnumType.STRING)
    TaskState state;

}
