package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateLoginDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseLoginDto;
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

    @PostMapping("task/login")
    public ResponseEntity<CreateLoginDto> fazerLogin(@RequestBody ResponseLoginDto dto) {
        CreateLoginDto response = userService.fazerLogin(dto);
        return ResponseEntity.status(HttpStatus.CONTINUE).body(response);
    }
}
