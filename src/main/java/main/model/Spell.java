package main.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Spell {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private String code; // Not sure
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String description;
    @ManyToOne(optional = false)
    private Wizard wizard;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private SpellCategory category;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private SpellAlignment alignment;
    @Column(nullable = false)
    private String image;
    @Column
    private int power;
    @Column(name = "created_on", nullable = false)
    private LocalDateTime createdOn;

    public Spell(String code, String name, String description, SpellCategory category, SpellAlignment alignment, String image, int power, LocalDateTime createdOn) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.category = category;
        this.alignment = alignment;
        this.image = image;
        this.power = power;
        this.createdOn = createdOn;
    }
}
