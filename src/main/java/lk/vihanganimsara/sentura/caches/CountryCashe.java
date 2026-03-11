package lk.vihanganimsara.sentura.caches;

import lk.vihanganimsara.sentura.model.Country;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class CountryCashe {
    private List<Country> countries = new ArrayList<>();
    private long lastFetchTime = 0;

    public List<Country> getCountries() {
        return countries;
    }

    public void setCountries(List<Country> countries) {
        this.countries = countries;
        this.lastFetchTime = System.currentTimeMillis();
    }

    public boolean isExpired() {
        long now = System.currentTimeMillis();
        return (now - lastFetchTime) > (10 * 60 * 1000);
    }
}
