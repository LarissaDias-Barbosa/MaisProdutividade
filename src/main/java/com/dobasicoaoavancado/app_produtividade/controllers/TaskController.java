package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.ChamarTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.UpdateResponseTaskDto;
import com.dobasicoaoavancado.app_produtividade.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("task/name")
    public ResponseEntity<ResponseTaskDto> criarTask(@RequestBody CreateTaskDto dto){
        ResponseTaskDto newTask = taskService.criarTask(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTask);
    }

    @GetMapping("task/{id}")
    public ResponseEntity<ResponseTaskDto> procurarTask(@RequestParam ChamarTaskDto dto) {
       ResponseTaskDto taskDto = taskService.procurarTask(dto);
       return ResponseEntity.status(HttpStatus.OK).body(taskDto);
    }

    @PutMapping("task/{id}")
    public ResponseEntity<UpdateResponseTaskDto> alterarTask(@RequestBody UpdateResponseTaskDto dto) {
        UpdateResponseTaskDto responseDto = taskService.alterarTask(dto);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }
}
