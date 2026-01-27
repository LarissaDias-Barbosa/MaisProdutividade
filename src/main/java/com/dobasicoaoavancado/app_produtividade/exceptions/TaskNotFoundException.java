package com.dobasicoaoavancado.app_produtividade.exceptions;

public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(String message){
        super(message);
    }

}
