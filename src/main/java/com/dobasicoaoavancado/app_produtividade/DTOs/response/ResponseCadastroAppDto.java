package com.dobasicoaoavancado.app_produtividade.DTOs.response;

import com.dobasicoaoavancado.app_produtividade.model.enums.PacotesPlanos;
import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;

import java.util.List;

public record ResponseCadastroAppDto(String email, String senha, PacotesPlanos planos) {
}
