package com.dobasicoaoavancado.app_produtividade.model;

import com.dobasicoaoavancado.app_produtividade.model.enums.PacotesPlanos;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String email;

    @Column
    private String senha;

    @Column
    private String prazo;

    @Enumerated(EnumType.STRING)
    private PacotesPlanos planos;

    @OneToMany(fetch = FetchType.LAZY, mappedBy= "users", cascade = CascadeType.ALL ) //Relação um para muitos, um usuário pode ter várias atrefas
    private List<Task> tasks = new ArrayList<>();


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public PacotesPlanos getPlanos() {
        return planos;
    }

    public void setPlanos(PacotesPlanos planos) {
        this.planos = planos;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
}
