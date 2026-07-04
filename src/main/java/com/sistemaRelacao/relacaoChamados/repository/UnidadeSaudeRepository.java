package com.sistemaRelacao.relacaoChamados.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemaRelacao.relacaoChamados.model.UnidadeSaude;

public interface UnidadeSaudeRepository
        extends JpaRepository<UnidadeSaude, Long> {

    //Optional<UnidadeSaude> findByNome(String nome);
    Optional<UnidadeSaude> findByNomeIgnoreCase(String nome);

}