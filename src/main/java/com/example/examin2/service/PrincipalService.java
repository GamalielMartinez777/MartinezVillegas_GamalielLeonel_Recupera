package com.example.examin2.service;

import com.example.examin2.model.Jugador;
import com.example.examin2.model.Partida;
import com.example.examin2.model.Tiro;
import com.example.examin2.model.mune.EstadoPartida;
import com.example.examin2.repository.JugadorRepository;
import com.example.examin2.repository.PartidaRepository;
import com.example.examin2.repository.TiroRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Random;

@Service
public class PrincipalService {

    public JugadorRepository jugadorRepository;
    public PartidaRepository partidaRepository;
    public TiroRepository tiroRepository;

    public PrincipalService(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }

    public Partida iniciarPartida(Long id_jugador, double apuesta){
        Jugador jugador = new Jugador();
        jugador.setId_jugador(id_jugador);

        if(!jugadorRepository.existsById(id_jugador)){
            System.out.println("Jugador Inactivo");
        }

        if(apuesta > jugador.getSaldo()){
            System.out.println("Saldo insuficiente");
        }else{
            jugador.setSaldo(jugador.getSaldo() - apuesta);
        }

        Partida partida = Partida.builder()
                .fecha(new Date())
                .estado(EstadoPartida.EN_JUEGO)
                .jugador(jugador)
                .build();

        return partidaRepository.save(partida);
    }

    public Tiro realizarTiro(Long id_partida){
        Partida partida = new Partida();
        partida.setId_partida(id_partida);

        Jugador jugador = new Jugador();

        Random r = new Random();

        var dado1 = r.nextInt(6) + 1;
        var dado2 = r.nextInt(6) + 1;
        var suma = dado2 + dado1;

        var estado_partida = false;

        if(suma == 7 || suma == 11){
            estado_partida = true;
            partida.setEstado(EstadoPartida.FINALIZADA);
            //jugador.setSaldo();
        }else if(suma == 2 || suma == 3 || suma == 12){
            partida.setEstado(EstadoPartida.FINALIZADA);
        }else{
            partida.setEstado(EstadoPartida.EN_JUEGO);
        }

        partida.setFecha(new Date());

        Tiro tiro = Tiro.builder()
                .id_partida(partida)
                .valor_dado_1(dado1)
                .valor_dado_2(dado2)
                .suma(suma)
                .es_ganador(estado_partida)
                .build();

        return tiroRepository.save(tiro);
    }
}
