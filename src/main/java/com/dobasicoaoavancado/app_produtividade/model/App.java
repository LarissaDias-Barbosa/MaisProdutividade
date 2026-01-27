package com.dobasicoaoavancado.app_produtividade.model;

import jakarta.persistence.*;
import com.dobasicoaoavancado.app_produtividade.model.Task;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "app")
public class App {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "app")
    private List<User> users;

    @OneToMany(mappedBy = "task")
    private List<Task> tasks;
}
