package com.example.CapiBoots.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "temporada")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Temporada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "idSerie") // FK en la tabla temporada
    private Series serie; // ← el campo debe llamarse "serie"

    @OneToMany(mappedBy = "idtemporada", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Contenidos> contenidos;
}