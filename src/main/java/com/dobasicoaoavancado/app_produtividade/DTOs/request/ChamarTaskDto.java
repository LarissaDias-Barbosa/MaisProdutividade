package com.dobasicoaoavancado.app_produtividade.DTOs.request;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;
import jakarta.validation.Valid;

public record ChamarTaskDto(Long id, @Valid String taskTitulo, StatusTask status) {
}
