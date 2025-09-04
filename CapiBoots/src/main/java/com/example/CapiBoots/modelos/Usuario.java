package com.example.CapiBoots.modelos;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_usuario", unique = true, nullable = false, length = 255)
    private String nombreUsuario;

    @Column(name = "clave", length = 100)
    private String clave;

    // ✅ Fecha de alta: se asigna automáticamente
    @CreationTimestamp
    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    @Column(name = "edad")
    private Integer edad;

    @Column(name = "genero")
    private Byte genero;

    @Column(name = "correo", length = 60)
    private String correo;

    @Column(name = "pais")
    private String pais;

    @Column(name = "avatar", length = 225)
    private String avatar;

    @Column(name = "amigo")
    private Long amigo;

    @Column(name = "borrar_amigo")
    private Boolean borrar_amigo = false;

    @Column(name = "suscripcion")
    private Boolean suscripcion = false;

    @Column(name = "cancelar_suscripcion")
    private Boolean cancelar_suscripcion = false;

    @Column(name = "control_parental")
    private Boolean control_parental = false;

    @Column(name = "editar_perfil")
    private Boolean editar_perfil = false;

    @Column(name = "soporte", length = 225)
    private String soporte;

    @Column(name = "token_restaurar_contra")
    private String tokenRestaurarContra;

    // Relaciones
    @ManyToMany
    @JoinTable(
            name = "seguimientos",
            joinColumns = @JoinColumn(name = "id_seguidor"),
            inverseJoinColumns = @JoinColumn(name = "id_seguido")
    )
    private List<Usuario> seguidos = new ArrayList<>();

    @ManyToMany(mappedBy = "seguidos")
    private List<Usuario> seguidores = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "usuarios_roles",
            joinColumns = @JoinColumn(name = "USUARIO_ID"),
            inverseJoinColumns = @JoinColumn(name = "ROL_ID")
    )
    private List<Rol> roles = new ArrayList<>();

    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Accesos> accesos;
}