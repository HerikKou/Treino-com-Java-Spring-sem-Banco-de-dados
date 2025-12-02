package Testando.Testando.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import Testando.Testando.DTO.Carro;

@Service
public class CarroService {
    

    public List<Carro> obterTodosCarros() {
        return List.of(
            new Carro("Model S", "Tesla", 2020, "ABC1234", "Vermelho"),
            new Carro("Civic", "Honda", 2018, "DEF5678", "Azul"),
            new Carro("SKYLINE R34", "Nissan", 2019, "GHI9012", "Prata")
        );
    }
}
