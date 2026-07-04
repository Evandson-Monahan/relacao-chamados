package com.sistemaRelacao.relacaoChamados.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sistemaRelacao.relacaoChamados.model.Setor;
import com.sistemaRelacao.relacaoChamados.repository.SetorRepository;

@Configuration
public class CargaInicial {

    @Bean
    CommandLineRunner carregarSetores(SetorRepository setorRepository) {

        return args -> {

            if (setorRepository.count() == 0) {

                Setor setor1 = new Setor();
                setor1.setNome("Setor 1");

                Setor setor2 = new Setor();
                setor2.setNome("Setor 2");

                Setor setor3 = new Setor();
                setor3.setNome("Setor 3");

                setorRepository.save(setor1);
                setorRepository.save(setor2);
                setorRepository.save(setor3);

                System.out.println("Setores carregados.");
            }
        };
    }
}