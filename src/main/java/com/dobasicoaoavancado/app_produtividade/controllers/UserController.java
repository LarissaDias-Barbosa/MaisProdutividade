package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateLoginDto;
import com.dobasicoaoavancado.app_produtividade.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> fazerLogin(@RequestBody CreateLoginDto dto){
        try {
            userService.fazerLogin(dto);
            return ResponseEntity.status(HttpStatus.OK).body("Login feito com sucesso");
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Login com dados erados, tente novamente");
        }
    }
}
