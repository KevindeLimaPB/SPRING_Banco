package com.banco.sistema.BancoService;

import com.banco.sistema.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BancoRepository extends JpaRepository<Clientes, Long> {

    Optional<Clientes> findById(Long id);

    
}
