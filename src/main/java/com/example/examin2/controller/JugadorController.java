package com.example.examin2.controller;

import com.example.examin2.model.Jugador;
import com.example.examin2.service.PrincipalService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin({"*"})
@RequestMapping("jugadores/")
public class JugadorController {

    public PrincipalService principalService;

}
