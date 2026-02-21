package com.dobasicoaoavancado.app_produtividade.service;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateWorkspaceDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseWorkspaceDto;
import com.dobasicoaoavancado.app_produtividade.model.Users;
import com.dobasicoaoavancado.app_produtividade.model.Workspace;
import com.dobasicoaoavancado.app_produtividade.repositories.WorkspaceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class WorkspaceService {

    private final WorkspaceRepository repository;

    public WorkspaceService(WorkspaceRepository repository) {
        this.repository = repository;
    }

    public ResponseWorkspaceDto criarWorkspace(Users user, CreateWorkspaceDto dto){
        Workspace workspace = new Workspace();
        workspace.setName(dto.name());
        workspace.setOwner(user);
        workspace.setCreatedAt(LocalDateTime.now());

        repository.save(workspace);

        return new ResponseWorkspaceDto(
                workspace.getId(),
                workspace.getName(),
                workspace.getCreatedAt()
        );


    }
}
