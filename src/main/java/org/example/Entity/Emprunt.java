package org.example.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "emprunt")
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDate dateEmprunt;
    @Column(nullable = false)
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEmprunt statut;
    @Column(nullable = false, length = 100)
    private String nomEmprunt;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livre_id", nullable = false)
    private Livre livre;



}
