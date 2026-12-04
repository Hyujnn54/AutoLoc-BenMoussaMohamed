package tn.esprit.autoloc.Services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Services.IReservationService;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.web.dto.ReservationDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDto> getReservationsByClientEmail(String email) {
        return reservationRepository.findByClient_EmailIgnoreCase(email).stream()
                .map(this::toDto)
                .toList();
    }

    private ReservationDto toDto(Reservation reservation) {
        return new ReservationDto(
                reservation.getIdReservation(),
                reservation.getDateDebut(),
                reservation.getDateFin(),
                reservation.getStatut(),
                reservation.getVehicule().getImmatriculation(),
                reservation.getVehicule().getMarque(),
                reservation.getVehicule().getModele(),
                reservation.getVehicule().getCategorie(),
                reservation.getVehicule().getTarifJournalier());
    }
}
