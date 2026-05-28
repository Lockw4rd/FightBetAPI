package com.apostas.api.controller;

import com.apostas.api.entity.Lutador;
import com.apostas.api.repository.LutadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lutadores")
@RequiredArgsConstructor
public class LutadorController {

    private final LutadorRepository repository;

    @GetMapping
    public List<Lutador> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Lutador salvar(@RequestBody Lutador lutador) {
        return repository.save(lutador);
    }
}

