package Testando.Testando.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Testando.Testando.DTO.Pessoa;
import Testando.Testando.Service.PessoaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/treino")
public class Controller{

    private final PessoaService pessoaService;
    public Controller(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }
    @GetMapping("/obterPessoas")
    public List<Pessoa> obterPessoas() {
        return pessoaService.obterTodasPessoas();
    }
    

    
    
}