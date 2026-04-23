package com.example.examin2.service;

import com.example.examin2.model.Jugador;
import com.example.examin2.model.Partida;
import com.example.examin2.model.mune.EstadoPartida;
import com.example.examin2.repository.JugadorRepository;
import com.example.examin2.repository.PartidaRepository;
import org.springframework.stereotype.Service;

@Service
public class SecondaryService {

    public PartidaRepository partidaRepository;
    public JugadorRepository jugadorRepository;

    public SecondaryService(PartidaRepository partidaRepository, JugadorRepository jugadorRepository) {
        this.partidaRepository = partidaRepository;
        this.jugadorRepository = jugadorRepository;
    }

    public Partida finalizarPartidaManual(Long partidaId){
        var match = partidaRepository.findById(partidaId);

        Partida partida = new Partida();
        partida.setId_partida(partidaId);
        partida.setEstado(EstadoPartida.FINALIZADA);

        return partidaRepository.save(partida);
    }

    public Jugador recargarSaldo(Long id, double monto){
        var id_jugador = jugadorRepository.findById(id);

        Jugador jugador = Jugador.builder()
                .id_jugador(id)
                .saldo(monto)
                .build();

        return jugadorRepository.save(jugador);
    }
}
