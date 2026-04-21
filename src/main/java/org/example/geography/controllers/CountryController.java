package controllers;

import dtos.CountryDto;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import services.CountryService;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class CountryController {
    private final CountryService service;

    @PostMapping("/create-country")
    public CountryDto save(CountryDto dto) {
        return service.save(dto);
    }

    @GetMapping("/get-country-by-id")
    public CountryDto getById(@RequestParam Long id) {
        return service.getById(id);
    }

    @GetMapping("/")
    public String hello() {
        return "Hello, world";
    }
}
