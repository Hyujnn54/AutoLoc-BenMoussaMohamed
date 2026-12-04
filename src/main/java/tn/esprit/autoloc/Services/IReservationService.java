package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.web.dto.ReservationDto;

import java.util.List;

public interface IReservationService {

    List<ReservationDto> getReservationsByClientEmail(String email);
}
