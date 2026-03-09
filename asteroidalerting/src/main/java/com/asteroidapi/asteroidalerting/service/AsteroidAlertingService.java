package com.asteroidapi.asteroidalerting.service;

import com.asteroidapi.asteroidalerting.client.NasaClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
public class AsteroidAlertingService {

    private  NasaClient nasaClient;

    @Autowired
    public  AsteroidAlertingService asteroidAlertingService(NasaClient nasaClient){
        this.nasaClient=nasaClient;
    }

    public void alert() {
      log.info("Aletring service called");
      //from and to date
      final LocalDate fromDate = LocalDate.now();
      final LocalDate toDate = LocalDate.now().plusDays(7);

      //calling for nasa api to get the astroid data
      log.info("Getting asteroid list form: {} to {}", fromDate,toDate);
      nasaClient.getNeoAsteroids(fromDate,toDate);


    }
}
