package com.example.metarapp.controllers;

import com.example.metarapp.entities.MetarEntity;
import com.example.metarapp.repositories.MetarRepository;
import com.example.metarapp.services.MetarService;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/airport")
@Validated
public class MetarController {

    @Autowired
    private MetarRepository metarRepository;
    @Autowired
    private MetarService metarService;

    @GetMapping(path="/{icaoCode}/METAR")
    public ResponseEntity<MetarEntity> findMetarData(
            @PathVariable
            @Pattern(regexp = "^[A-Z]{4}$", message = "ICAO code must be 4 uppercase letters")
            String icaoCode
    ) {
        return ResponseEntity.ok(metarService.findByIcaoCode(icaoCode));
    }

    @PostMapping(path="/{icaoCode}/METAR")
    public @ResponseBody ResponseEntity<Void> saveMetarData(
            @PathVariable
            @Pattern(regexp = "^[A-Z]{4}$", message = "ICAO code must be 4 uppercase letters")
            String icaoCode,
            @RequestBody String metar_info
    ) {
        metarService.saveMetarData(icaoCode, metar_info);
        return ResponseEntity.ok().build();
    }
}
