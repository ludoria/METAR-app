package com.example.metarapp.controllers;

import com.example.metarapp.entities.SubscriptionsEntity;
import com.example.metarapp.requests.AirportSubscriptionRequest;
import com.example.metarapp.services.SubscriptionsService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/subscriptions")
@Validated
public class SubscriptionsController {

    @Autowired
    SubscriptionsService subscriptionsService;

    @GetMapping
    public ResponseEntity<Iterable<SubscriptionsEntity>> findAll() {
        return ResponseEntity.ok(subscriptionsService.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> subscribe(@Valid @RequestBody AirportSubscriptionRequest icaoCodeJSON) {
        subscriptionsService.subscribe(icaoCodeJSON);
        return ResponseEntity.ok().build();
    }

    /*
    @PutMapping(path="/subscriptions/{icaoCode}")
    public HttpStatus unsubscribe(@PathVariable String icaoCode) {
        subscriptionsService.unsubscribe(icaoCode);
        return HttpStatus.OK;
    }
     */

    @DeleteMapping(path="/{icaoCode}")
    public ResponseEntity<Void> delete(
            @PathVariable
            @Pattern(regexp = "^[A-Z]{4}$", message = "ICAO code must be 4 uppercase letters")
            String icaoCode
    ) {
        subscriptionsService.delete(icaoCode);
        return ResponseEntity.ok().build();
    }
}
