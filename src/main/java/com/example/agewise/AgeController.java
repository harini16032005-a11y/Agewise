package com.example.agewise;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;




@RestController
@CrossOrigin("*")
public class AgeController {

    @Autowired
    private AgeService ageService;

    @GetMapping("/age")
    public AgeResponse calculateAge(@RequestParam LocalDate dob) {

        return ageService.calculateAge(dob);
    }
}