package com.dobasicoaoavancado.app_produtividade.DTOs.response;

import java.time.LocalDateTime;

public record ResponseWorkspaceDto(Long id, String name, LocalDateTime createdAt) {
}
