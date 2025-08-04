package com.interview.TaskManager.Mapper;

import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;
import com.interview.TaskManager.Dtos.Response.UserResponseDto;
import com.interview.TaskManager.Model.Task;
import com.interview.TaskManager.Model.User;
import org.springframework.stereotype.Component;

@Component
public class TaskManagerMapper {

    public UserResponseDto userToResponseDto(User user, String token) {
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


    public User taskToEntity(CreateUserDto userDto) {
        if (userDto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());

        return user;
    }

    public Task taskToEntity(CreateTaskDto createTaskDto, User user) {
        if (createTaskDto == null) {
            return null;
        }

        Task task = new Task();
        task.setTitle(createTaskDto.getTitle());
        task.setDescription(createTaskDto.getDescription());
        task.setLimitDate(createTaskDto.getLimitDate());
        task.setState(createTaskDto.getTaskState());
        task.setUser(user);

        return task;
    }

    public TaskResponseDto taskToResponseDto(Task task) {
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


}
