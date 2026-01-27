package com.dobasicoaoavancado.app_produtividade.exceptions;

public class AppNotFoundException extends RuntimeException{
    public AppNotFoundException(String message) {
       super(message);
    }

}
