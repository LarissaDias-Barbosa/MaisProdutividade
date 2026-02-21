package com.dobasicoaoavancado.app_produtividade.DTOs.response;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusPriority;
import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;

public record ResponseTaskDto(Long id, String taskTitulo, StatusTask status, StatusPriority statusPriority) {
}
