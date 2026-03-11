package lk.vihanganimsara.sentura.controller;

import lk.vihanganimsara.sentura.model.Country;
import lk.vihanganimsara.sentura.services.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/countries")
@CrossOrigin
public class CountryController {
    @Autowired
    private CountryService service;

    @GetMapping
    public List<Country> getCountries(){
        return service.getCountries();
    }

    @GetMapping("/search")
    public List<Country> search(@RequestParam String q){
        return service.searchCountries(q);
    }
}
