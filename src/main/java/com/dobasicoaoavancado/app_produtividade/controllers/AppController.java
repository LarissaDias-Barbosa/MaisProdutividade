package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseCadastroAppDto;
import com.dobasicoaoavancado.app_produtividade.service.AppService;
import com.dobasicoaoavancado.app_produtividade.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/app")
public class AppController {

    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @PostMapping
    public ResponseEntity<?> cadastro(ResponseCadastroAppDto dto) {
        try {
            appService.cadastro(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body("Cadastro realizado com sucesso");
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("este nome, já está sendo utilizado");
        }
    }
}
