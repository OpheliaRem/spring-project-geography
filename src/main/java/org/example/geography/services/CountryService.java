package services;

import dtos.CountryDto;
import lombok.AllArgsConstructor;
import models.Country;
import org.springframework.stereotype.Service;
import repositories.CountryRepo;

@Service
@AllArgsConstructor
public class CountryService {
    private final CountryRepo repo;

    private static Country dtoToModel(CountryDto dto) {
        Country country = new Country();
        country.setName(dto.getName());
        country.setArea(dto.getArea());
        country.setPopulation(dto.getPopulation());
        return country;
    }

    private static CountryDto modelToDto(Country country) {
        CountryDto dto = new CountryDto();
        dto.setName(country.getName());
        dto.setArea(country.getArea());
        dto.setPopulation(country.getPopulation());
        return dto;
    }

    public CountryDto save(CountryDto dto) {
        return modelToDto(repo.save(dtoToModel(dto)));
    }

    public CountryDto getById(Long id) {
        return modelToDto(repo.getReferenceById(id));
    }
}
