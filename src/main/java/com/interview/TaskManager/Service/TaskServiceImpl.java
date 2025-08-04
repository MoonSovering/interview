package com.interview.TaskManager.Service;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;
import com.interview.TaskManager.Exception.BusinessException;
import com.interview.TaskManager.Interface.ITaskService;
import com.interview.TaskManager.Mapper.TaskManagerMapper;
import com.interview.TaskManager.Model.Task;
import com.interview.TaskManager.Model.User;
import com.interview.TaskManager.Repository.ITaskJpaRepository;
import com.interview.TaskManager.Repository.IUserJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements ITaskService {

    private final ITaskJpaRepository repository;
    private final JwtService jwt;
    private final TaskManagerMapper mapper;
    private final IUserJpaRepository userRepository;
    @Override
    public TaskResponseDto createTask(CreateTaskDto body, String token) {
        try {
            String username = jwt.extractSubject(token);
            Optional<User> user = userRepository.findByUsername(username);
            if(!user.isPresent()){
                throw  new BusinessException("El usuario: "+username+" No pudo ser encontrado");
            }
            body.setUserId(user.get().getUserId());
            Task task = mapper.toEntity(body, user.get());
            Task newTask = repository.saveAndFlush(task);
            return mapper.toDto(newTask);

        }catch (BusinessException e){
            throw new BusinessException("Ocurrio un error al intentar crear la tarea: "+e.getErrorMessage());
        }
    }

    @Override
    public TaskResponseDto changeState(ChangeTaskStateDto body, String token) {

        try {
            String username = jwt.extractSubject(token);
            Optional<User> user = userRepository.findByUsername(username);
            if(!user.isPresent()){
                throw new BusinessException("El usuario: "+username+" No pudo ser encontrado");
            }

            Optional<Task> existingTaskOpt = repository.findById(body.getTaskId());
            if(!existingTaskOpt.isPresent()){
                throw new BusinessException("La tarea con ID: "+body.getTaskId()+" no fue encontrada");
            }

            Task existingTask = existingTaskOpt.get();
            if(!existingTask.getUser().getUserId().equals(user.get().getUserId())){
                throw new BusinessException("No tienes permisos para modificar esta tarea");
            }

            if(body.getState() != null){
                existingTask.setState(body.getState());
            }

            if(body.getTitle() != null && !body.getTitle().trim().isEmpty()){
                existingTask.setTitle(body.getTitle());
            }

            if(body.getDescription() != null){
                existingTask.setDescription(body.getDescription());
            }

            if(body.getLimitDate() != null){
                existingTask.setLimitDate(body.getLimitDate());
            }
            Task updatedTask = repository.saveAndFlush(existingTask);
            return mapper.toDto(updatedTask);

        }catch (BusinessException e){
            throw new BusinessException("Ocurrió un error al intentar actualizar la tarea: "+e.getErrorMessage());
        }
    }
}
