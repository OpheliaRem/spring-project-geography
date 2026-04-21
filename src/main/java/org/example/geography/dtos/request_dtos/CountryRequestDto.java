package org.example.geography.dtos.request_dtos;

import org.example.geography.models.country_specific.FormOfGovernment;
import java.util.List;

public record CountryRequestDto (
    String name,
    Float area,
    Integer population,
    List<Long> continentIds,
    FormOfGovernment formOfGovernment
) {}
