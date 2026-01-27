package com.dobasicoaoavancado.app_produtividade.service;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateLoginDto;
import com.dobasicoaoavancado.app_produtividade.model.User;
import com.dobasicoaoavancado.app_produtividade.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public CreateLoginDto fazerLogin(CreateLoginDto dto){
        if(userRepository.findByEmail(dto.email()).isPresent()){
            throw new RuntimeException("Login com dados incorretos, tente novamente");
        }

        User user = new User();
        user.setEmail(dto.email());
        user.setSenha(dto.senha());

        userRepository.save(user);

        return new CreateLoginDto(
                user.getEmail(),
                user.getSenha()
        );
    }
}
