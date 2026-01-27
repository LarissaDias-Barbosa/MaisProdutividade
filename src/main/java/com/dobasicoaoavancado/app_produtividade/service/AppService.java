package com.dobasicoaoavancado.app_produtividade.service;

import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseCadastroAppDto;
import com.dobasicoaoavancado.app_produtividade.exceptions.AppNotFoundException;
import com.dobasicoaoavancado.app_produtividade.model.App;
import com.dobasicoaoavancado.app_produtividade.repositories.AppRepository;
import org.springframework.stereotype.Service;

@Service
public class AppService {

    private final AppRepository appRepository;

    public AppService(AppRepository appRepository) {
        this.appRepository = appRepository;
    }

    public ResponseCadastroAppDto cadastro(ResponseCadastroAppDto dto){
       if(appRepository.findByEmail(dto.email()).isPresent()){
           throw new AppNotFoundException("Este email, já está sendo utilizado");
       }

       App app = new App();
       app.setTask(dto.email());

       appRepository.save(app);

       return new ResponseCadastroAppDto(
               app.getTask()
       );
    }
}
