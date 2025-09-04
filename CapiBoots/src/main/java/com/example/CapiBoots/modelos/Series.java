package com.example.CapiBoots.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "series")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Series {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 45)
    private String nombre;

    @Column(name = "descripcion", length = 225)
    private String descripcion;

    @Column(name = "imagen_logo", length = 225)
    private String imagenLogo;

    @Column(name = "imagen_fondo", length = 225)
    private String imagenFondo;

    @Column(name = "ruta_video", length = 225)
    private String rutaVideo;

    @Column(columnDefinition = "BOOLEAN DEFAULT 1")
    private Boolean novedad = true;

    @OneToMany(mappedBy = "idserie", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Contenidos> contenidos;

    @OneToMany(mappedBy = "serie", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Temporada> temporadas;
}