package Testando.Testando.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import Testando.Testando.DTO.Carro;
import Testando.Testando.DTO.Pessoa;

@Service
public class PessoaService {
   private final CarroService carroService;
    private final HabilidadesService habilidadesService;
    public PessoaService(CarroService carroService, HabilidadesService habilidadesService) {
        this.carroService = carroService;
        this.habilidadesService = habilidadesService;
    }
    public List<Pessoa> obterTodasPessoas() {
        return List.of(
            new Pessoa("Herik", 19, "São Paulo", carroService.obterTodosCarros(), habilidadesService.obterTodasHabilidades())

        );
    }
}
