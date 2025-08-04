package com.interview.TaskManager.Controller;

import com.interview.TaskManager.Dtos.Request.ChangeTaskStateDto;
import com.interview.TaskManager.Dtos.Request.CreateTaskDto;
import com.interview.TaskManager.Dtos.Request.SearchFilterTaskDto;
import com.interview.TaskManager.Dtos.Response.TaskResponseDto;
import com.interview.TaskManager.Interface.ITaskService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tasks")
public class TaskController {

    private final ITaskService taskService;

    public TaskController(ITaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create")
    public ResponseEntity<TaskResponseDto> createTask(
            @Valid @RequestBody CreateTaskDto request,
            BindingResult errorResult,
            HttpServletRequest httpRequest) {

        if (errorResult.hasErrors()) {
            return ResponseEntity.badRequest().build();
        }

        String token = httpRequest.getHeader("Authorization").replace("Bearer ", "");
        TaskResponseDto response = taskService.createTask(request, token);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/change-state")
    public ResponseEntity<TaskResponseDto> changeState(
            @Valid @RequestBody ChangeTaskStateDto request,
            BindingResult errorResult,
            HttpServletRequest httpRequest) {

        if (errorResult.hasErrors()) {
            return ResponseEntity.badRequest().build();
        }

        String token = httpRequest.getHeader("Authorization").replace("Bearer ", "");
        TaskResponseDto response = taskService.changeState(request, token);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TaskResponseDto>> getAllTasks(HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization").replace("Bearer ", "");
        List<TaskResponseDto> response = taskService.getAllTask(token);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/personal")
    public ResponseEntity<List<TaskResponseDto>> getPersonalTasks(HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization").replace("Bearer ", "");
        List<TaskResponseDto> response = taskService.getPersonalTask(token);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/search")
    public ResponseEntity<List<TaskResponseDto>> getFilteredTasks(
            @Valid @RequestBody SearchFilterTaskDto request,
            BindingResult errorResult,
            HttpServletRequest httpRequest){

        if (errorResult.hasErrors()) {
            return ResponseEntity.badRequest().build();
        }
        String token = httpRequest.getHeader("Authorization").replace("Bearer ", "");
        List<TaskResponseDto> response = taskService.getFiltersTask(request, token);
        return ResponseEntity.ok(response);
    }
}