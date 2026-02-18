package com.dobasicoaoavancado.app_produtividade.DTOs.request;

import java.time.LocalDateTime;

public record CreateWorkspaceDto(String name, String owner, LocalDateTime createdAt) {
}
