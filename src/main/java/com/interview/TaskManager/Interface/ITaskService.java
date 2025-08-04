package com.interview.TaskManager.Interface;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Request.SearchFilterTaskDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;

import java.util.List;

public interface ITaskService {

    TaskResponseDto createTask(CreateTaskDto body, String token);
    TaskResponseDto changeState(ChangeTaskStateDto body, String token);

    List<TaskResponseDto> getAllTask(String token);
    List<TaskResponseDto> getPersonalTask(String token);

    List<TaskResponseDto> getFiltersTask(SearchFilterTaskDto filters, String token);
}
