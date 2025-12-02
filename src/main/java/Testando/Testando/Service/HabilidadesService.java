package Testando.Testando.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import Testando.Testando.DTO.Habilidades;

@Service
public class HabilidadesService {
    public List<Habilidades> obterTodasHabilidades() {
       return List.of(
            new Habilidades("Java", "Avançado"),
            new Habilidades("Spring Boot", "Intermediário"),
            new Habilidades("SQL", "Básico")
        );
    }
}
