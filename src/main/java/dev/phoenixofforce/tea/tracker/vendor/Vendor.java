package dev.phoenixofforce.tea.tracker.vendor;

import dev.phoenixofforce.tea.tracker.BaseEntity;
import dev.phoenixofforce.tea.tracker.location.Location;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name = "vendor")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Vendor extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String website;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    @ToString.Exclude
    private Location location;
}
