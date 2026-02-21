package com.dobasicoaoavancado.app_produtividade.model;

import com.dobasicoaoavancado.app_produtividade.model.enums.StatusPriority;
import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;
import jakarta.persistence.*;

@Entity
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String taskTitulo;

    @Enumerated(EnumType.STRING)
    private StatusTask status;

    @Enumerated(EnumType.STRING)
    private StatusPriority statusPriority;

    @ManyToOne //Muitos para um, relação muitas tarefas podem estar relacionadas a uma pessoa
    @JoinColumn(name= "user_id") //Faz junção com outra tabela, 'user_id'
    private Users user;

    @ManyToOne
    @JoinColumn(name= "workspace_id")
    private Workspace workspace;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusPriority getStatusPriority() {
        return statusPriority;
    }

    public void setStatusPriority(StatusPriority statusPriority) {
        this.statusPriority = statusPriority;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
    }

    public String getTaskTitulo() {
        return taskTitulo;
    }

    public void setTaskTitulo(String taskTitulo) {
        this.taskTitulo = taskTitulo;
    }

    public StatusTask getStatus() {
        return status;
    }

    public void setStatus(StatusTask status) {
        this.status = status;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }
}
