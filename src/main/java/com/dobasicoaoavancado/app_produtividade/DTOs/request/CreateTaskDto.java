package com.dobasicoaoavancado.app_produtividade.DTOs.request;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusPriority;
import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;

public record CreateTaskDto(String taskTitulo, StatusTask status, StatusPriority statusPriority) {
}
