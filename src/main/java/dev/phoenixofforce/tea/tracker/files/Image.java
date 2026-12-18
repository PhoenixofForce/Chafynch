package dev.phoenixofforce.tea.tracker.files;

import lombok.*;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "image")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String extension;

}
