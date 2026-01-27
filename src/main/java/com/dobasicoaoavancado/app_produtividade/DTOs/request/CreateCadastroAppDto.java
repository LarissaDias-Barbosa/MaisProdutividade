package com.dobasicoaoavancado.app_produtividade.DTOs.request;

import jakarta.validation.Valid;

public record CreateCadastroAppDto(@Valid String email,
                                   String senha) {
}


