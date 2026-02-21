package com.dobasicoaoavancado.app_produtividade.DTOs.response;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;

public record UpdateResponseTaskDto(Long id, StatusTask status, String titulo) {
}
