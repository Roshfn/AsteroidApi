package com.asteroidapi.asteroidalerting.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDate;
import java.util.List;
@Service
public class NasaClient {

    @Value("${nasa.neo.api.url}")
    private String nasaNeoApiUrl;

    @Value("${nasa.api.key}")
    private String nasaApiKey;

    public List<Asteroid> getNeoAsteroids(final LocalDate fromDate, final LocalDate toDate) {
        final RestTemplate restTemplate = new RestTemplate();

        final NasaNeoResponse nasaNeoResponse=
                restTemplate.getForObject(getUrl(fromDate, toDate), NasaNeoResponse.class);
    }

    public String getUrl(final LocalDate fromDate, final LocalDate toDate){
        String apiUrl= UriComponentsBuilder.fromHttpUrl(nasaNeoApiUrl)
                .queryParam("start_date", fromDate)
                .queryParam("end_date", toDate)
                .queryParam("api_key", nasaApiKey)
                .toUrlString();
        return apiUrl;
    }
}
