import java.util.List;

import org.springframework.stereotype.Service;

import Testando.Testando.DTO.Carro;

@Service
public class CarroService{


    public Carro cadastrarCarro(String modelo, String fabricante, int ano, String placa, String cor) {
        return new Carro(modelo, fabricante, ano, placa, cor);
    }
    public List<Carro> obterTodosCarros() {
        // Lógica para obter todos os carros (exemplo fictício)
        return List.of(
            new Carro("Modelo A", "Fabricante A", 2020, "ABC-1234", "Vermelho"),
            new Carro("Modelo B", "Fabricante B", 2021, "DEF-5678", "Azul")
        );
    }
    public List<Carro> buscarCarrosPorFabricante(String fabricante) {
        // Lógica para buscar carros por fabricante (exemplo fictício)
        return List.of(
            new Carro("Modelo A", fabricante, 2020, "ABC-1234", "Vermelho")
        );
    }
    public List<Carro> buscarCarrosPorAno(int ano) {
        // Lógica para buscar carros por ano (exemplo fictício)
        return List.of(
            new Carro("Modelo B", "Fabricante B", ano, "DEF-5678", "Azul")
        );
    }
    

}