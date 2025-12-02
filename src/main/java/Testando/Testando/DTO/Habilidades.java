package Testando.Testando.DTO;

public class Habilidades {
    private String habilidade;
    private String nivel;
    public Habilidades(String habilidade, String nivel) {
        this.habilidade = habilidade;
        this.nivel = nivel;
    }
    public String getHabilidade() {
        return habilidade;
    }
    public void setHabilidade(String habilidade) {
        this.habilidade = habilidade;
    }
    public String getNivel() {
        return nivel;
    }
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
