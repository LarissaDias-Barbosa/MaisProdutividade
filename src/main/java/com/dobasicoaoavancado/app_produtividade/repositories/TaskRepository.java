package com.dobasicoaoavancado.app_produtividade.repositories;

import com.dobasicoaoavancado.app_produtividade.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByTaskTitulo(String taskTitulo);
    Optional<Task> findById(Long id);
}
