package com.educenter.educenterback.controller;

import com.mosofty.rh.model.Days;
import com.mosofty.rh.utilities.CraUtilities;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;


@RestController
@RequestMapping("/api/v1/cra")
public class CalendarApi {


    @GetMapping("/get-configured-month")
    public ResponseEntity<List<Days>> getConfigurationMonth() {
        LocalDate startDate = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
        LocalDate endDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).plusDays(1);
        List<Days> listLocalDate = CraUtilities.listDaysMonth(startDate, endDate);

        return new ResponseEntity<>(listLocalDate, HttpStatus.OK);
    }
}
