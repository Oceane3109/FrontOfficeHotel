package com.hotel.frontoffice.dao;

import com.hotel.frontoffice.model.Reservation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Repository
public class ReservationDao {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${backoffice.api.url}")
    private String backofficeUrl;

    public List<Reservation> findAll() {
        ResponseEntity<List<Reservation>> response = restTemplate.exchange(
            backofficeUrl + "/api/reservations",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Reservation>>() {}
        );
        return response.getBody();
    }

    public List<Reservation> findByDate(LocalDate date) {
        ResponseEntity<List<Reservation>> response = restTemplate.exchange(
            backofficeUrl + "/api/reservations?date=" + date,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Reservation>>() {}
        );
        return response.getBody();
    }
}
