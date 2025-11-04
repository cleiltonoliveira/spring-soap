package com.soap_server;

import com.baeldung.springsoap.gen.Country;
import com.baeldung.springsoap.gen.Currency;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CountryRepository {

    private static final Map<String, Country> countries = new HashMap<>();

    @PostConstruct
    public void initData() {
        var spainCountry = new Country();
        spainCountry.setName("Spain");
        spainCountry.setCapital("Madrid");
        spainCountry.setCurrency(Currency.EUR);
        spainCountry.setPopulation(150000000);

        var polandCountry = new Country();
        polandCountry.setName("Poland");
        polandCountry.setCapital("Warsaw");
        polandCountry.setCurrency(Currency.EUR);
        polandCountry.setPopulation(150000000);

        countries.put("Spain", spainCountry);
        countries.put("Poland", polandCountry);
    }

    public Country findCountry(String name) {
        return countries.get(name);
    }
}
