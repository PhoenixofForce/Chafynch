package dev.phoenixofforce.tea.tracker.tea.type;

import dev.phoenixofforce.tea.tracker.BaseEntity;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name = "tea_type")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class TeaType extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;
}
