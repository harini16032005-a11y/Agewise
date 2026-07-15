package com.example.agewise;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Service;



@Service
public class AgeService {

    public AgeResponse calculateAge(LocalDate dob) {

        LocalDate today = LocalDate.now();

        Period period = Period.between(dob, today);

        return new AgeResponse(
                period.getYears(),
                period.getMonths(),
                period.getDays()
        );
    }
}