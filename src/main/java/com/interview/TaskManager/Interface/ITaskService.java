package com.interview.TaskManager.Interface;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;

public interface ITaskService {

    TaskResponseDto createTask(CreateUserDto body);
    TaskResponseDto changeState(ChangeTaskStateDto body);
}
