package lk.vihanganimsara.sentura.services;

import lk.vihanganimsara.sentura.caches.CountryCashe;
import lk.vihanganimsara.sentura.model.Country;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CountryService {
    @Autowired
    private CountryCashe cache;

    private final String API_URL = "https://restcountries.com/v3.1/all?fields=name,capital,region,population,flags";
    public List<Country> getCountries() {

        if (!cache.isExpired() && !cache.getCountries().isEmpty()) {
            return cache.getCountries();
        }

        RestTemplate restTemplate = new RestTemplate();
        List<Map<String,Object>> response =
                restTemplate.getForObject(API_URL, List.class);

        List<Country> countries = new ArrayList<>();

        for(Map<String,Object> c : response){

            Map nameMap = (Map) c.get("name");
            String name = (String) nameMap.get("common");

            List<String> capitalList = (List<String>) c.get("capital");
            String capital = (capitalList != null && !capitalList.isEmpty()) ? capitalList.get(0) : "N/A";

            String region = (String) c.get("region");

            Integer population = (Integer) c.get("population");

            Map flags = (Map) c.get("flags");
            String flag = (String) flags.get("png");

            Country country = new Country();
            country.setName(name);
            country.setCapital(capital);
            country.setRegion(region);
            country.setPopulation(population);
            country.setFlag(flag);

            countries.add(country);
        }

        cache.setCountries(countries);

        return countries;
    }

    public List<Country> searchCountries(String keyword){

        return getCountries().stream()
                .filter(c -> c.getName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }
}
