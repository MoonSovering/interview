package com.interview.TaskManager.Interface;

import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.UserResponseDto;

public interface IUserService {
    UserResponseDto createUser(CreateUserDto body);
}
