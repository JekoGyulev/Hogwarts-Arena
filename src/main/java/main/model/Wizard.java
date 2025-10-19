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
public class Wizard {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false) // Must be hashed
    private String password;
    @Column(name = "avatar_url", nullable = false)
    private String avatarUrl;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private WizardAlignment alignment;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private House house;
    @OneToMany(mappedBy = "wizard")
    private List<Spell> spells;
    @Column(name = "created_on", nullable = false)
    private LocalDateTime createdOn;
    @Column(name = "updated_on", nullable = false)
    private LocalDateTime updatedOn;

}
