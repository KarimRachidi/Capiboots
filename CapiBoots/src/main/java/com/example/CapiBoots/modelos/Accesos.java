package com.example.CapiBoots.modelos;

import com.example.CapiBoots.modelos.metodos.TimeConverter;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "accesos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Accesos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Correcto: @CreationTimestamp maneja la fecha
    @CreationTimestamp
    @Column(name = "fecha_inicio")
    @Convert(converter = TimeConverter.class)
    private LocalDateTime fecha_inicio;

    @ManyToOne
    @JoinColumn(name = "id_usuario") // ❗ Usa guion bajo, coherente con convención
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_contenido")
    private Contenidos contenido;

    @Convert(converter = TimeConverter.class)
    @Column(name = "fecha_fin")
    private LocalDateTime fecha_fin;

    @Column(columnDefinition = "BOOLEAN DEFAULT false")
    private Boolean terminado = false;
}