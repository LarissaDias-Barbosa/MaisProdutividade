package com.dobasicoaoavancado.app_produtividade.repositories;

import com.dobasicoaoavancado.app_produtividade.model.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    Optional<Workspace> findByOwner(String owner);
}
