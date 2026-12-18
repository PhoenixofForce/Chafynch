package dev.phoenixofforce.tea.tracker.session;

import dev.phoenixofforce.tea.tracker.BaseEntity;
import dev.phoenixofforce.tea.tracker.session.infusion.Infusion;
import dev.phoenixofforce.tea.tracker.tea.Tea;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.*;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "session")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Session extends BaseEntity {

    @Formula("""
        (Select count(*)
        From session s
        Where s.tea_id = tea_id and s.id <= id)
        """)
    private Long sessionNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tea_id", nullable = false)
    @ToString.Exclude
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Tea tea;

    private Instant startTime;

    private Instant lastUpdated;

    private BigDecimal weight;

    private BigDecimal volume;

    private String brewingMethod;

    private String location;

    private String people;

    private Integer rating;

    private String sessionSummary;

    private String nextSessionHint;

    @OneToMany(mappedBy = "session", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<SessionTastingNote> tastingNotes = new ArrayList<>();

    @OneToMany(mappedBy = "session", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("startTime")
    @ToString.Exclude
    private List<Infusion> infusions = new ArrayList<>();

    public void addInfusion(Infusion infusion) {
        this.infusions.add(infusion);
        infusion.setSession(this);
    }

    public void addTastingNote(SessionTastingNote tastingNote) {
        this.tastingNotes.add(tastingNote);
        tastingNote.setSession(this);
    }

}
