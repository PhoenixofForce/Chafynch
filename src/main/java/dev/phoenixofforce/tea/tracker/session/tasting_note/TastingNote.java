package dev.phoenixofforce.tea.tracker.session.tasting_note;

import dev.phoenixofforce.tea.tracker.BaseEntity;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name = "tasting_note")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class TastingNote extends BaseEntity {

    private String note;

}
