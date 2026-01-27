package com.dobasicoaoavancado.app_produtividade.DTOs.request;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;

public record UpdateRequestTaskDto(StatusTask status, String name) {
}
