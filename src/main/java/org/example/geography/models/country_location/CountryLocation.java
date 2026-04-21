package models.country_location;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import models.Continent;
import models.Country;

@Entity
@Table(name = "country_locations")
@Data
@NoArgsConstructor
public class CountryLocation {
    @EmbeddedId
    private CountryLocationId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("countryId")
    @JoinColumn(name = "country_id", nullable = false)
    Country country;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("continentId")
    @JoinColumn(name = "continent_id", nullable = false)
    Continent continent;
}
