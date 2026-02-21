package com.dobasicoaoavancado.app_produtividade.DTOs.request;

import com.dobasicoaoavancado.app_produtividade.model.enums.PacotesPlanos;
import jakarta.validation.Valid;

public record CreateCadastroAppDto(@Valid String email,
                                   String senha,
                                   PacotesPlanos planos) {
}


