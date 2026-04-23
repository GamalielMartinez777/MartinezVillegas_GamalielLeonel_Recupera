package com.example.examin2.service;

import com.example.examin2.model.Partida;
import com.example.examin2.repository.PartidaRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class SimpleService {

    public PartidaRepository partidaRepository;

    public SimpleService(PartidaRepository partidaRepository) {
        this.partidaRepository = partidaRepository;
    }

    public List<Partida> obtenerHistorialPartidas(Long id_jugador){
        return partidaRepository.findAllById(Collections.singleton(id_jugador));
    }
}
