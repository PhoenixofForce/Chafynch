package dev.phoenixofforce.tea.tracker.tea;

import dev.phoenixofforce.tea.tracker.BaseEntity;
import dev.phoenixofforce.tea.tracker.files.Image;
import dev.phoenixofforce.tea.tracker.location.Location;
import dev.phoenixofforce.tea.tracker.tea.cultivar.Cultivar;
import dev.phoenixofforce.tea.tracker.tea.type.TeaType;
import dev.phoenixofforce.tea.tracker.vendor.Vendor;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.*;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tea")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Tea extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cultivar_id")
    @ToString.Exclude
    private Cultivar cultivar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tea_type_id")
    @ToString.Exclude
    private TeaType teaType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id")
    @ToString.Exclude
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Vendor vendor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "origin_location_id")
    @ToString.Exclude
    private Location originLocation;

    private BigDecimal price;

    private LocalDate purchaseDate;

    private BigDecimal weightGrams;

    private String descriptionMd;

    private Integer harvestYear;

    private String harvestLabel;

    private String website;

    private Integer rating;

    @ManyToMany
    @JoinTable(name = "tea_image",
        joinColumns = @JoinColumn(name = "tea_id"),
        inverseJoinColumns = @JoinColumn(name = "image_id"))
    @OrderColumn(name = "position")
    private List<Image> images = new ArrayList<>();
}
