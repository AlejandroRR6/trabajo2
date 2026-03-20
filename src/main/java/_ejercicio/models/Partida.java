package _ejercicio.models;

public class Partida {

    private String juego;
    private int puntuacion;
    private int duracionMinutos;

    public Partida(String juego, int puntuacion, int duracionMinutos) {
        this.juego = juego;
        this.puntuacion = puntuacion;
        this.duracionMinutos = duracionMinutos;
    }

    public String getJuego() {
        return juego;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }
}