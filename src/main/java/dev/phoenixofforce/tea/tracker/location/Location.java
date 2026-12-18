package dev.phoenixofforce.tea.tracker.location;

import dev.phoenixofforce.tea.tracker.BaseEntity;

import lombok.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "location")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Location extends BaseEntity {

    @Column(nullable = false)
    private String country;

    private String province;

    private String city;

    @Min(-180)
    @Max(180)
    private Double longitude;

    @Min(-90)
    @Max(90)
    private Double latitude;
}
