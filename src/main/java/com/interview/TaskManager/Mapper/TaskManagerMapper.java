package com.interview.TaskManager.Mapper;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;
import com.interview.TaskManager.Dtos.Response.UserResponseDto;
import com.interview.TaskManager.Model.Task;
import com.interview.TaskManager.Model.User;
import org.springframework.stereotype.Component;

@Component
public class TaskManagerMapper {

    public UserResponseDto toResponseDto(User user, String token) {
        if (user == null) {
            return null;
        }

        return new UserResponseDto(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                token
        );
    }


    public User toEntity(CreateUserDto userDto) {
        if (userDto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());

        return user;
    }

    public Task toEntity(CreateTaskDto createTaskDto, User user) {
        if (createTaskDto == null) {
            return null;
        }

        Task task = new Task();
        task.setTitle(createTaskDto.getTitle());
        task.setDescription(createTaskDto.getDescription());
        task.setLimitDate(createTaskDto.getLimitDate());
        task.setState(createTaskDto.getState());
        task.setUser(user);

        return task;
    }

    public TaskResponseDto toDto(Task task) {
        if (task == null) {
            return null;
        }

        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getLimitDate(),
                task.getState()
        );
    }

    public Task toEntity(ChangeTaskStateDto changeTaskStateDto, User user) {
        if (changeTaskStateDto == null) {
            return null;
        }

        Task task = new Task();
        task.setTitle(changeTaskStateDto.getTitle());
        task.setDescription(changeTaskStateDto.getDescription());
        task.setLimitDate(changeTaskStateDto.getLimitDate());
        task.setState(changeTaskStateDto.getState());
        task.setUser(user);

        return task;
    }

}
