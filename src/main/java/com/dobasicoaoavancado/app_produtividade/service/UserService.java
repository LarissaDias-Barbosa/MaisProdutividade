package com.dobasicoaoavancado.app_produtividade.service;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateLoginDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseLoginDto;
import com.dobasicoaoavancado.app_produtividade.exceptions.UserNotFoundException;
import com.dobasicoaoavancado.app_produtividade.model.User;
import com.dobasicoaoavancado.app_produtividade.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public CreateLoginDto fazerLogin(ResponseLoginDto dto){

        User user = userRepository.findByEmail(dto.email()).orElseThrow(()-> new UserNotFoundException("Login inválido"));


        if(!user.getSenha().equals(dto.senha())){
            throw new UserNotFoundException("Login inválido");
        }

        return new CreateLoginDto(
                user.getEmail(),
                user.getSenha()
        );
    }
}
