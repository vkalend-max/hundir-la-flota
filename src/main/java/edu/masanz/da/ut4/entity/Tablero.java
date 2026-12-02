package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

public class Tablero {
    private int anchura;
    private double altura;
    private String nombreJugador;
    private Barco barco1;
    private Barco barco2;
    private Barco barco3;

    public Tablero(int anchura, double altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocar(Barco barco){
        if (barco.getColumna() >= anchura
                || barco.getColumna() < 0){
            return false;
        }
        if (barco.getFila() >= altura
                || barco.getFila() < 0){
            return false;
        }
        if (barco.isVertical()){
//            if (barco.getFila() + barco.getLongitud())

        }
        return true;
    }

    public boolean hayColision(Barco barco , Barco barcs){
        if (barco.getColumna() == barcs.getColumna()
                || barco.getFila() == barcs.getFila()){
            return false;
        }
        return true;
    }
}
