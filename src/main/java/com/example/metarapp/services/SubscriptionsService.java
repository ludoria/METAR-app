package com.example.metarapp.services;

import com.example.metarapp.entities.SubscriptionsEntity;
import com.example.metarapp.exceptions.AirportAlreadyExistsException;
import com.example.metarapp.exceptions.NoSuchAirportExistsException;
import com.example.metarapp.repositories.SubscriptionsRepository;
import com.example.metarapp.requests.AirportSubscriptionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SubscriptionsService {

    @Autowired
    private SubscriptionsRepository subscriptionsRepository;

    public Iterable<SubscriptionsEntity> findAll() {
        return subscriptionsRepository.findAll();
    }

    public void subscribe(AirportSubscriptionRequest icaoCodeJSON) {
        String icaoCode = icaoCodeJSON.getIcaoCode();
        Optional<SubscriptionsEntity> existingSubscription = subscriptionsRepository.findByIcaoCode(icaoCode);
        if (existingSubscription.isEmpty()) {

            SubscriptionsEntity subscriptionsEntity = new SubscriptionsEntity();
            subscriptionsEntity.setIcao_code(icaoCode);
            subscriptionsEntity.setActive_subscription(true);

            subscriptionsRepository.save(subscriptionsEntity);
        } else {
            if(existingSubscription.get().getActive_subscription()) {
                throw new AirportAlreadyExistsException("Airport already subscribed!!");
            } else {
                existingSubscription.get().setActive_subscription(true);
                subscriptionsRepository.save(existingSubscription.get());
            }
        }
    }

    public void delete(String icaoCode) {
        if(subscriptionsRepository.findByIcaoCode(icaoCode).isEmpty()) {
            throw new NoSuchAirportExistsException("Cannot delete. Airport " + icaoCode + " not found.");
        }
        subscriptionsRepository.deleteByIcaoCode(icaoCode);
    }

    /*
    public String unsubscribe(String icaoCode) {
        Optional<SubscriptionsEntity> existingSubscription = subscriptionsRepository.findByIcaoCode(icaoCode);

        if(existingSubscription.isEmpty()) {
            subscriptionsRepository.setSubscriptionInfoByIcaoCode(icaoCode, true);
            return "Airport subscribed successfully.";
        }
    }
    */
}
