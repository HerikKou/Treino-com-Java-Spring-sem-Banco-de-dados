package Testando.Testando.DTO;

import java.util.List;

public class Pessoa {
    private String nome;
    private int idade;
    private String cidade;
    private List<Carro> carros;
   private List<Habilidades> habilidades;
    public Pessoa(String nome, int idade, String cidade, List<Carro> carros, List<Habilidades> habilidades) {
    this.nome = nome;
    this.idade = idade;
    this.cidade = cidade;
    this.carros = carros;
    this.habilidades = habilidades;
}
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getCidade() {
        return cidade;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    public List<Carro> getCarros() {
        return carros;
    }
    public void setCarros(List<Carro> carros) {
        this.carros = carros;
    }
    public List<Habilidades> getHabilidades() {
        return habilidades;
    }
    public void setHabilidades(List<Habilidades> habilidades) {
        this.habilidades = habilidades;
    }
    
    
}
