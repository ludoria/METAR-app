package com.example.metarapp.services;

import com.example.metarapp.entities.MetarEntity;
import com.example.metarapp.entities.SubscriptionsEntity;
import com.example.metarapp.exceptions.AirportAlreadyExistsException;
import com.example.metarapp.exceptions.NoSuchAirportExistsException;
import com.example.metarapp.repositories.MetarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MetarService {

    @Autowired
    private MetarRepository metarRepository;

    public MetarEntity findByIcaoCode(String icaoCode) {
        Optional<MetarEntity> metarEntity = metarRepository.findByIcaoCode(icaoCode);

        if(metarEntity.isEmpty()) {
            throw new NoSuchAirportExistsException("No metar info for given airport.");
        } else {
            return metarEntity.get();
        }
    }

    public void saveMetarData(String icaoCode, String metar_info) {
        Optional<MetarEntity> existingMetarInfo = metarRepository.findByIcaoCode(icaoCode);

        if(existingMetarInfo.isEmpty()) {
            MetarEntity metarEntity = new MetarEntity();
            metarEntity.setIcaoCode(icaoCode);
            metarEntity.setMetarInfo(metar_info);
            metarRepository.save(metarEntity);
        } else {
            MetarEntity metarEntity = existingMetarInfo.get();
            metarEntity.setMetarInfo(metar_info);
            metarRepository.save(metarEntity);
        }
    }
}
