package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.ChamarTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.UpdateRequestTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseTaskDto;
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

    @GetMapping("task{id}")
    public ResponseEntity<String> procurarTask(@RequestParam ChamarTaskDto dto) {
        try {
            taskService.procurarTask(dto);
            return ResponseEntity.status(HttpStatus.OK).body("Task encontrada com sucesso");
        } catch(Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Já existe uma task com este nome");
        }
    }

    @PutMapping
    public ResponseEntity<?> alterarTask(@RequestBody UpdateRequestTaskDto dto){
        try{
            taskService.alterarTask(dto);
            return ResponseEntity.status(HttpStatus.OK).body("Task, alterada com sucesso");
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Esta task, não existe para altarar");
        }
    }
}
