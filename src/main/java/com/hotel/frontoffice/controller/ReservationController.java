package com.hotel.frontoffice.controller;

import com.hotel.frontoffice.dao.ReservationDao;
import com.hotel.frontoffice.model.Reservation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ReservationController {
    private final ReservationDao reservationDao;

    public ReservationController(ReservationDao reservationDao) {
        this.reservationDao = reservationDao;
    }

    @GetMapping("/reservations")
    public String list(
            @RequestParam(value = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Model model
    ) {
        List<Reservation> reservations = (date == null)
            ? reservationDao.findAll()
            : reservationDao.findByDate(date);
        model.addAttribute("reservations", reservations);
        model.addAttribute("date", date);
        return "reservations";
    }
}
