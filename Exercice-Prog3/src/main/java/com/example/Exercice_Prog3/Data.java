package com.example.Exercice_Prog3;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;


import java.time.LocalDateTime;

@Component
public class Data {

    private final ControllerReservation controllerReservation;

    // Injection automatique du Controller existant
    public Data(ControllerReservation controllerReservation) {
        this.controllerReservation = controllerReservation;
    }

    @PostConstruct
    public void init() {
        controllerReservation.getReservations().add(
                new Reservation(1, "Mm", "03455555", "LL.mail", 1, "chambre amoureux",
                        LocalDateTime.now().plusDays(1))
        );
        controllerReservation.getReservations().add(
                new Reservation(2, "Andy", "034000000", "Andy@mail", 4, "chambre d'ôte",
                        LocalDateTime.of(2026, 1, 4, 1, 5, 1))
        );
    }
}

