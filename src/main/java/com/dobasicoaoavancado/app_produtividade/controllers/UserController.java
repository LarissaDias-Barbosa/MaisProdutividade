package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateCadastroAppDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateLoginDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseCadastroAppDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseLoginDto;
import com.dobasicoaoavancado.app_produtividade.model.User;
import com.dobasicoaoavancado.app_produtividade.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<CreateCadastroAppDto> fazerCadastro(@RequestBody ResponseCadastroAppDto dto){
        CreateCadastroAppDto response = userService.fazerCadastro(dto);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<CreateLoginDto> fazerLogin(@RequestBody ResponseLoginDto dto) {
        CreateLoginDto response = userService.fazerLogin(dto);
        return ResponseEntity.status(HttpStatus.CONTINUE).body(response);
    }

    @PostMapping("/buscar")
    public ResponseEntity<User> buscarPorId(@PathVariable Long id){
        User user = userService.buscarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }
}
