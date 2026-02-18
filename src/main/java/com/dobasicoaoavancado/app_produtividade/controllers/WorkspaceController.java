package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateWorkspaceDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseWorkspaceDto;
import com.dobasicoaoavancado.app_produtividade.model.User;
import com.dobasicoaoavancado.app_produtividade.service.WorkspaceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/workspaces")
public class WorkspaceController {

    public final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @PostMapping
    public ResponseWorkspaceDto criarWorkspace(@RequestBody CreateWorkspaceDto dto, @AuthenticationPrincipal User user){
       return workspaceService.criarWorkspace(user, dto);
    }
}
