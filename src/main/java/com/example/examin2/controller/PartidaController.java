package com.example.examin2.controller;

import com.example.examin2.model.Jugador;
import com.example.examin2.model.Partida;
import com.example.examin2.service.PrincipalService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin({"*"})
@RequestMapping("partidas/")
public class PartidaController {

    public PrincipalService principalService;

    @PostMapping
    public Partida partida(@RequestParam Long id,
                           @RequestParam double apuesta){
        return principalService.iniciarPartida(id, apuesta);
    }

}
