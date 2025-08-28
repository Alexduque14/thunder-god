package br.edu.unifei.duque.thor;

import java.util.ArrayList;
import java.util.List;

public abstract class Divindade extends Ser {
    private String fraqueza;
    private String governa;
    private String sexo;
    private List<Poder> poderes = new ArrayList<Poder>();

    public String getFraqueza() {
        return fraqueza;
    }
    public void setFraqueza(String fraqueza) {
        this.fraqueza = fraqueza;
    }
    public String getGoverna() {
        return governa;
    }
    public void setGoverna(String governa) {
        this.governa = governa;
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    public List<Poder> getPoderes() {
        return poderes;
    }
    public void setPoderes(List<Poder> poderes) {
        this.poderes = poderes;
    }
}
