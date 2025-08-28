package br.edu.unifei.duque.thor;

import java.util.Date;

public abstract class Mortal extends Ser{

    private Date nascimento;
    private Divindade hospeda;

    public Date getNascimento(){
        return nascimento;
    }
    public Date setNascimento(Date nascimento){
        return this.nascimento = nascimento;
    }
    
    public Divindade getHospeda(){
        return hospeda;
    }
    public Divindade setHospeda(Divindade hospeda){
        return this.hospeda = hospeda;
    }
}
