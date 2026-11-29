package dev.valkravchenko.backend.place;

import jakarta.persistence.*;

@Entity
@Table(name = "places")
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "country_code", nullable = false, length = 2)
    private String countryCode;

    protected Place() {
    }

    public Place(String name, String countryCode) {
        this.name = name;
        this.countryCode = countryCode;
    }

    public Place(Long id, String name, String countryCode) {
        this(name, countryCode);
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCountryCode() {
        return countryCode;
    }
}
