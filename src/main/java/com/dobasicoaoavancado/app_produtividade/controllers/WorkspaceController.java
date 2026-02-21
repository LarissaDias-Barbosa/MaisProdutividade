package com.dobasicoaoavancado.app_produtividade.controllers;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateWorkspaceDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseWorkspaceDto;
import com.dobasicoaoavancado.app_produtividade.model.Users;
import com.dobasicoaoavancado.app_produtividade.service.UserService;
import com.dobasicoaoavancado.app_produtividade.service.WorkspaceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workspaces")
public class WorkspaceController {

    public final WorkspaceService workspaceService;

    public final UserService userService;

    public WorkspaceController(WorkspaceService workspaceService, UserService userService) {
        this.workspaceService = workspaceService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseWorkspaceDto criarWorkspace(@RequestBody CreateWorkspaceDto dto, @RequestParam Long userId ){
        Users user = userService.buscarPorId(userId);
       return workspaceService.criarWorkspace(user, dto);
    }
}
