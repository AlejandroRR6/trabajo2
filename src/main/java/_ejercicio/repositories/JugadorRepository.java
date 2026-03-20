package _ejercicio.repositories;

import _ejercicio.models.Jugador;
import _ejercicio.models.Partida;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JugadorRepository {

    public List<Jugador> obtenerJugadores() {

        List<Jugador> jugadores = new ArrayList<>();

        jugadores.add(new Jugador("Carlos",22,"Colombia",
                Arrays.asList(
                        new Partida("FIFA",3,40),
                        new Partida("Call of Duty",5,60)
                )));

        jugadores.add(new Jugador("Ana",25,"Mexico",
                Arrays.asList(
                        new Partida("Minecraft",8,120)
                )));

        jugadores.add(new Jugador("Luis",19,"Argentina",
                new ArrayList<>()));

        jugadores.add(new Jugador("Pedro",30,"Chile",
                Arrays.asList(
                        new Partida("Fortnite",2,50)
                )));

        for(int i=5;i<=20;i++){
            jugadores.add(new Jugador("Jugador"+i,20,"Colombia",new ArrayList<>()));
        }

        return jugadores;
    }
}