package _ejercicio.models;

import java.util.List;

public class Jugador {

    private String nombre;
    private int edad;
    private String pais;
    private List<Partida> partidas;

    public Jugador(String nombre, int edad, String pais, List<Partida> partidas) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.partidas = partidas;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getPais() {
        return pais;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }
}