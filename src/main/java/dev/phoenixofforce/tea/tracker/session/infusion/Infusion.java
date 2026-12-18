package dev.phoenixofforce.tea.tracker.session.infusion;

import dev.phoenixofforce.tea.tracker.BaseEntity;
import dev.phoenixofforce.tea.tracker.session.Session;

import lombok.*;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "infusion")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Infusion extends BaseEntity {

    private Instant startTime;

    private BigDecimal infusionTime;

    private BigDecimal temperature;

    private Integer rating;

    private boolean isRinse;

    @OneToMany(mappedBy = "infusion", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<InfusionTastingNote> tastingNotes = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    @ToString.Exclude
    private Session session;

    public void addTastingNote(InfusionTastingNote tastingNote) {
        this.tastingNotes.add(tastingNote);
        tastingNote.setInfusion(this);
    }

}
