package com.example.Exercice_Prog3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequestMapping("/booking")
@RestController
public class ControllerReservation {

    List<Reservation> reservations = new ArrayList<>();


    public List<Reservation> getReservations() {
        return reservations;
    }

    public ControllerReservation setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
        return this;
    }
    @GetMapping
    public List<Reservation> findAllReservationSave(){
        return reservations;

    }
    @PostMapping
    public ResponseEntity<?> saveAndSearchRoomNumberAvailableOrNot(@RequestBody Reservation res){

        for (Reservation r : reservations){
            if ( res.getNumeroChambre() == r.getNumeroChambre() && r.getDate().isAfter(LocalDateTime.now())){
                return  ResponseEntity
                        .status(HttpStatus.CONFLICT)
                        .body("chambre num : " + res.getNumeroChambre() + " déjà prise ");
            }

        }

     reservations.add(res);

        return ResponseEntity.ok(reservations);
    }


}
