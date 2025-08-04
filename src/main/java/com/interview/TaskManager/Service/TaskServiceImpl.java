package com.interview.TaskManager.Service;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.SearchFilterTaskDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;
import com.interview.TaskManager.Enum.UserType;
import com.interview.TaskManager.Exception.BusinessException;
import com.interview.TaskManager.Interface.ITaskService;
import com.interview.TaskManager.Mapper.TaskManagerMapper;
import com.interview.TaskManager.Model.Task;
import com.interview.TaskManager.Model.User;
import com.interview.TaskManager.Repository.ITaskJpaRepository;
import com.interview.TaskManager.Repository.IUserJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements ITaskService {

    private final ITaskJpaRepository repository;
    private final JwtService jwt;
    private final TaskManagerMapper mapper;
    private final IUserJpaRepository userRepository;
    @Override
    @Transactional
    public TaskResponseDto createTask(CreateTaskDto body, String token) {
        try {
            String username = jwt.extractSubject(token);
            Optional<User> user = userRepository.findByUsername(username);
            if(!user.isPresent()){
                throw  new BusinessException("El usuario: "+username+" No pudo ser encontrado");
            }
            body.setUserId(user.get().getUserId());
            Task task = mapper.taskToEntity(body, user.get());
            Task newTask = repository.saveAndFlush(task);
            return mapper.taskToResponseDto(newTask);

        }catch (BusinessException e){
            throw new BusinessException("Ocurrio un error al intentar crear la tarea: "+e.getErrorMessage());
        }
    }

    @Override
    @Transactional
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

            if(body.getTaskState() != null){
                existingTask.setState(body.getTaskState());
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
            return mapper.taskToResponseDto(updatedTask);

        }catch (BusinessException e){
            throw new BusinessException("Ocurrió un error al intentar actualizar la tarea: "+e.getErrorMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDto> getAllTask(String token) {
        try {
            String username = jwt.extractSubject(token);
            User user = userRepository.findByUsername(username).get();
            if(user == null){
                throw  new BusinessException("El usuario: "+username+" No pudo ser encontrado");
            }
            if(user.getUserType() != UserType.ADMINISTRATOR){
                throw new BusinessException("El usuario no tiene los permisos necesarios para realizar esta operación, permiso necesario: "+UserType.ADMINISTRATOR);
            }

            List<Task> tasks = repository.findAll();
            if (tasks.isEmpty()){
                throw new BusinessException("No se han podido encontrar tareas en la lista de tareas");
            }
            return tasks.stream()
                    .map(mapper::taskToResponseDto)
                    .toList();

        }catch (BusinessException e){
            throw new BusinessException("Ha ocurrido un problema al intentar obtener todas las tareas: " + e.getErrorMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDto> getPersonalTask(String token) {
        try {
            String username = jwt.extractSubject(token);
            User user = userRepository.findByUsername(username).get();
            if(user == null){
                throw  new BusinessException("El usuario: "+username+" No pudo ser encontrado");
            }
            List<Task> tasks = repository.findByUserId(user.getUserId());
            if (tasks.isEmpty()){
                throw new BusinessException("No se han podido encontrar tareas en la lista de tareas de: "+user.getUsername());
            }
            return tasks.stream()
                    .map(mapper::taskToResponseDto)
                    .toList();

        }catch (BusinessException e){
            throw new BusinessException("Ha ocurrido un error al intentar recuperar la tarea: "+e.getErrorMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDto> getFiltersTask(SearchFilterTaskDto filters, String token) {
        try {
            String username = jwt.extractSubject(token);
            User user = userRepository.findByUsername(username).get();
            if(user == null){
                throw new BusinessException("El usuario: "+username+" No pudo ser encontrado");
            }

            String stateStr = filters.getState() != null ? filters.getState().name() : null;

            switch (user.getUserType()) {
                case ADMINISTRATOR -> {
                    List<Task> tasks = repository.findAllTasksWithState(
                            stateStr
                    );


                    return tasks.stream()
                            .map(mapper::taskToResponseDto)
                            .toList();
                }
                case CLIENT -> {
                    List<Task> tasks = repository.findTasksByUserWithState(
                            stateStr,
                            user.getUserId()
                    );


                    return tasks.stream()
                            .map(mapper::taskToResponseDto)
                            .toList();
                }
                default -> throw new BusinessException("Tipo de usuario no válido");
            }

        }catch (BusinessException e){
            throw new BusinessException("Ha ocurrido un error al momento de obtener las tareas: "+e.getErrorMessage());
        }
    }

}
