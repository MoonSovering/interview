package com.interview.TaskManager.Interface;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;

public interface ITaskService {

    TaskResponseDto createTask(CreateTaskDto body, String token);
    TaskResponseDto changeState(ChangeTaskStateDto body, String token);
}
