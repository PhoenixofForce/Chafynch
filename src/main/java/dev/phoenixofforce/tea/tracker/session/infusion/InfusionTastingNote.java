package dev.phoenixofforce.tea.tracker.session.infusion;

import dev.phoenixofforce.tea.tracker.BaseEntity;
import dev.phoenixofforce.tea.tracker.session.tasting_note.TastingNote;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name = "infusion_tasting_notes")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class InfusionTastingNote extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "infusion_id", nullable = false)
    @ToString.Exclude
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Infusion infusion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tasting_note_id", nullable = false)
    @ToString.Exclude
    @OnDelete(action = OnDeleteAction.CASCADE)
    private TastingNote tastingNote;

    private String category;

    private String subCategory;
}
