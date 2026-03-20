package _ejercicio.controllers;

import _ejercicio.models.Partida;
import _ejercicio.models.Jugador;
import _ejercicio.repositories.JugadorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;
import java.util.IntSummaryStatistics;
import java.util.Comparator;

@Controller
public class JugadorController {

    private JugadorRepository repository = new JugadorRepository();

    //
    @GetMapping("/jugadores")
    public String listarJugadores(Model model){
        model.addAttribute("jugadores", repository.obtenerJugadores());
        return "jugadores";
    }

    // PETICIÓN 1 DEL EJERCICIO 15
    @GetMapping("/peticion1")
    public String nombresJugadores(Model model){

        List<Jugador> jugadores = repository.obtenerJugadores();

        List<String> nombres = jugadores.stream()
                .map(Jugador::getNombre)
                .collect(Collectors.toList());

        String resultado = String.join(", ", nombres);

        model.addAttribute("resultado", resultado);

        return "peticion1";
    }


@GetMapping("/peticion2")
public String estadisticasPartidas(Model model) {

    List<Jugador> jugadores = repository.obtenerJugadores();

    IntSummaryStatistics stats = jugadores.stream()
            .flatMap(j -> j.getPartidas().stream())
            .collect(Collectors.summarizingInt(p -> p.getDuracionMinutos()));

    model.addAttribute("conteo", stats.getCount());
    model.addAttribute("suma", stats.getSum());
    model.addAttribute("promedio", stats.getAverage());
    model.addAttribute("min", stats.getMin());
    model.addAttribute("max", stats.getMax());

    return "peticion2";
}

    @GetMapping("/peticion3")
    public String listaJuegos(Model model){

        List<Jugador> jugadores = repository.obtenerJugadores();

        List<String> juegos = jugadores.stream()
                .flatMap(j -> j.getPartidas().stream())
                .map(p -> p.getJuego())
                .collect(Collectors.toList());

        model.addAttribute("juegos", juegos);

        return "peticion3";
    }

    @GetMapping("/peticion4")
    public String peticion4(Model model){

        List<Jugador> jugadores = repository.obtenerJugadores();

        boolean sinPartidas = jugadores.stream()
                .anyMatch(j -> j.getPartidas().isEmpty());

        boolean masDeUnaPartida = jugadores.stream()
                .anyMatch(j -> j.getPartidas().size() > 1);

        boolean masDeTresPartidas = jugadores.stream()
                .noneMatch(j -> j.getPartidas().size() > 3);

        model.addAttribute("sinPartidas", sinPartidas);
        model.addAttribute("masDeUnaPartida", masDeUnaPartida);
        model.addAttribute("masDeTresPartidas", masDeTresPartidas);

        return "peticion4";
    }

    @GetMapping("/peticion5")
    public String peticion5(Model model){

        List<Jugador> jugadores = repository.obtenerJugadores();

        Partida partidaMasLarga = jugadores.stream()
                .flatMap(j -> j.getPartidas().stream())
                .max(Comparator.comparingInt(Partida::getDuracionMinutos))
                .orElse(null);

        model.addAttribute("partida", partidaMasLarga);

        return "peticion5";
    }

}