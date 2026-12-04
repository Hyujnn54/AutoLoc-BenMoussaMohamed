package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.Services.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDto;

import java.util.List;

@Tag(name = "Reservation", description = "Operations related to reservations")
@RestController
@RequiredArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(summary = "Récupérer les réservations d'un client par e-mail")
    @GetMapping
    public ResponseEntity<List<ReservationDto>> getReservationsByClientEmail(
            @RequestParam String clientEmail) {
        return ResponseEntity.ok(reservationService.getReservationsByClientEmail(clientEmail));
    }
}
