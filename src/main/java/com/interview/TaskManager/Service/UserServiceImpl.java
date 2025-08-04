package com.interview.TaskManager.Service;

import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.UserResponseDto;
import com.interview.TaskManager.Exception.BusinessException;
import com.interview.TaskManager.Interface.IUserService;
import com.interview.TaskManager.Mapper.TaskManagerMapper;
import com.interview.TaskManager.Model.User;
import com.interview.TaskManager.Repository.IUserJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {

    private final IUserJpaRepository repository;
    private final JwtService jwt;
    private final PasswordEncoder passwordEncoder;
    private final TaskManagerMapper mapper;
    @Override
    public UserResponseDto createUser(CreateUserDto body) {
        try {
            body.setPassword(passwordEncoder.encode(body.getPassword()));
            User user = mapper.toEntity(body);
            User newUser = repository.saveAndFlush(user);
            String token = jwt.generateToken(newUser);
            UserResponseDto createdUser = mapper.toResponseDto(newUser, token);
            return createdUser;
        }catch (BusinessException e){
            throw new BusinessException("Error al intentar crear el usuario: "+e.getErrorMessage());
        }
    }
}
