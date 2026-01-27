package com.dobasicoaoavancado.app_produtividade.repositories;

import com.dobasicoaoavancado.app_produtividade.model.App;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppRepository extends JpaRepository<App, Long>{
   Optional<App> findByEmail (String email);
}
