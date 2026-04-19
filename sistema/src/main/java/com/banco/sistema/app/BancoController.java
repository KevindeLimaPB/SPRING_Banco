package com.banco.sistema.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banco.sistema.BancoService.BancoRepository;
import com.banco.sistema.model.Clientes;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.*;

@RestController
@RequestMapping("/banco")
public class BancoController {
    
    @Autowired
    private BancoRepository repository;

    @GetMapping
    public ResponseEntity<Clientes> criar(@Valid @RequestBody Clientes clientes){
        return ResponseEntity.status(201).body(repository.save(clientes));
    }
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Clientes> buscar(@PathVariable Long id){
        return repository.findById(id)
                .map(cliente -> ResponseEntity.ok(cliente))
                .orElse(ResponseEntity.notFound().build());
    }
}
