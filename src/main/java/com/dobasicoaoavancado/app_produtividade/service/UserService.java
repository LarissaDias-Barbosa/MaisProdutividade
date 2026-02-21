package com.dobasicoaoavancado.app_produtividade.service;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateCadastroAppDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateLoginDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseCadastroAppDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseLoginDto;
import com.dobasicoaoavancado.app_produtividade.exceptions.UserNotFoundException;
import com.dobasicoaoavancado.app_produtividade.model.Users;
import com.dobasicoaoavancado.app_produtividade.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public CreateCadastroAppDto fazerCadastro(ResponseCadastroAppDto dto){

       if(userRepository.findByEmail(dto.email()).isPresent()) {
           throw new UserNotFoundException("Este usuário já possui cadastro");
       }

               Users user = new Users();
               user.setEmail(dto.email());
               user.setSenha(dto.senha());
               user.setPacotesPlanos(dto.planos());

        Users user = userRepository.save(user);

        return new CreateCadastroAppDto(
                user.getEmail(),
                user.getSenha(),
                user.getPlanos()
        );
    }

    public CreateLoginDto fazerLogin(ResponseLoginDto dto) {

        Users user = userRepository.findByEmail(dto.email()).orElseThrow(() -> new UserNotFoundException("Login inválido"));

        user.setEmail(dto.email());
        user.setSenha(dto.senha());

        return new CreateLoginDto(
                user.getEmail(),
                user.getSenha()
        );
    }

    public Users buscarPorId(Long userId) {

        return userRepository.findById(userId).orElseThrow(()  //Busca no repository, se o usuário existe, se não lança exceção
                -> new UserNotFoundException("Usuário não encontrado"));

    }

}
