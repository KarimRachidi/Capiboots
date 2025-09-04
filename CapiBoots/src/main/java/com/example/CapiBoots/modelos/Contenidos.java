package com.example.CapiBoots.modelos;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "contenidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contenidos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 225)
    private String nombre;

    @Column(name = "descripcion", length = 225)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "idserie")
    private Series idserie;

    @ManyToOne
    @JoinColumn(name = "idtemporada")
    private Temporada idtemporada;

    // ✅ Fecha de alta: se asigna automáticamente al crear
    @CreationTimestamp
    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    // ✅ Valor por defecto correcto en MySQL
    @Column(columnDefinition = "BOOLEAN DEFAULT 1")
    private Boolean novedad = true;

    @Column(name = "imagen_logo", length = 225)
    private String imagenLogo;

    @Column(name = "imagen_fondo", length = 225)
    private String imagenFondo;

    @Column(name = "ruta_video", length = 225)
    private String rutaVideo;

    @ManyToMany
    @JoinTable(
            name = "contenidos_categorias",
            joinColumns = @JoinColumn(name = "id_contenido"),
            inverseJoinColumns = @JoinColumn(name = "id_categoria")
    )
    private List<Categorias> categorias;

    @OneToMany(mappedBy = "contenido", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Accesos> accesos;
}