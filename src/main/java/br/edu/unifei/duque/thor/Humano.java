package br.edu.unifei.duque.thor;

public class Humano extends Mortal {
    private String profissao;
    private String sexo;
    
    public String getProfissao() {
        return profissao;
    }
    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
}
