package com.dobasicoaoavancado.app_produtividade.model;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String priority;

    @Column
    private String titulo;

    @Enumerated(EnumType.STRING)
    private StatusTask status;

    @ManyToOne //Muitos para um, relação muitas tarefas podem estar relacionadas a uma pessoa
    @JoinColumn(name= "user_id") //Faz junção com outra tabela, 'user_id'
    private User user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public StatusTask getStatus() {
        return status;
    }

    public void setStatus(StatusTask status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
