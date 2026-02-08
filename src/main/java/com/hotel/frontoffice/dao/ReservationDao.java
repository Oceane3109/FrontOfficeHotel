package com.hotel.frontoffice.dao;

import com.hotel.frontoffice.model.ApiResponse;
import com.hotel.frontoffice.model.Reservation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ReservationDao {
    private final RestTemplate restTemplate = createRestTemplate();

    @Value("${backoffice.api.url}")
    private String backofficeUrl;

    public List<Reservation> findAll() {
        ResponseEntity<ApiResponse<List<Reservation>>> response = restTemplate.exchange(
            backofficeUrl + "/api/reservations",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<ApiResponse<List<Reservation>>>() {}
        );
        ApiResponse<List<Reservation>> body = response.getBody();
        if (body == null || body.getData() == null) {
            return List.of();
        }
        return body.getData();
    }

    public List<Reservation> findByDate(LocalDate date) {
        List<Reservation> reservations = findAll();
        if (date == null) {
            return reservations;
        }
        List<Reservation> filtered = new ArrayList<>();
        String datePrefix = date.toString();
        for (Reservation r : reservations) {
            if (r.getDateHeureArrive() != null && r.getDateHeureArrive().startsWith(datePrefix)) {
                filtered.add(r);
            }
        }
        return filtered;
    }

    private RestTemplate createRestTemplate() {
        RestTemplate template = new RestTemplate();
        for (HttpMessageConverter<?> converter : template.getMessageConverters()) {
            if (converter instanceof MappingJackson2HttpMessageConverter jacksonConverter) {
                List<MediaType> mediaTypes = new ArrayList<>(jacksonConverter.getSupportedMediaTypes());
                mediaTypes.add(MediaType.APPLICATION_OCTET_STREAM);
                jacksonConverter.setSupportedMediaTypes(mediaTypes);
            }
        }
        return template;
    }
}
