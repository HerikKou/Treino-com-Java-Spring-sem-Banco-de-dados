package Testando.Testando.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import Testando.Testando.DTO.Carro;
import Testando.Testando.Service.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/treino")
public class Controller{

    private final CarroService carroService;
    public Controller(CarroService carroService) {
        this.carroService = carroService;
    }
    @PostMapping("/cadastrarCarro")
    public Carro cadastrarCarro(@RequestBody Carro carro) {
        return carroService.cadastrarCarro(carro.getModelo(), carro.getFabricante(), carro.getAno(), carro.getPlaca(), carro.getCor());
    }
    
    
    

    
    
}