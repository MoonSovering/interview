package com.interview.TaskManager.Interface;

import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Request.LoginUserDto;
import com.interview.TaskManager.Dtos.Response.LoginResponseDto;
import com.interview.TaskManager.Dtos.Response.UserResponseDto;

public interface IUserService {
    UserResponseDto createUser(CreateUserDto body);
    LoginResponseDto login(LoginUserDto body);
}
