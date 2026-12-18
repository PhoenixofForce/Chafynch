package dev.phoenixofforce.tea.tracker.tea.cultivar;

import dev.phoenixofforce.tea.tracker.BaseEntity;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name = "cultivar")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Cultivar extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;
}
