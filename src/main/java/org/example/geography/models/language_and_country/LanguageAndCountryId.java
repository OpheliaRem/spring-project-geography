package org.example.geography.models.country_and_language;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryAndLanguageId implements Serializable {
    @Column(name = "country_id")
    private Long countryId;

    @Column(name = "language_id")
    private Long languageId;
}
