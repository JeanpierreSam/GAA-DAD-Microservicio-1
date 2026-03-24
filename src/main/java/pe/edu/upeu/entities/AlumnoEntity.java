package pe.edu.upeu.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "alumno")
public class AlumnoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idalumno")
    private Integer idAlumno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "escuela_id", nullable = false)
    private EscuelaEntity escuela;

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 8, max = 8, message = "El DNI debe tener exactamente 8 caracteres")
    @Column(name = "dni", nullable = false, length = 8, unique = true)
    private String dni;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 40)
    @Column(name = "apellidos", nullable = false, length = 40)
    private String apellidos;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 40)
    @Column(name = "nombres", nullable = false, length = 40)
    private String nombres;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    @Column(name = "fecha_nac", nullable = false)
    private LocalDate fechaNac;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 100)
    @Column(name = "direccion", nullable = false, length = 100)
    private String direccion;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 9, max = 9, message = "El teléfono debe tener exactamente 9 caracteres")
    @Column(name = "telefono", nullable = false, length = 9)
    private String telefono;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no es válido")
    @Size(max = 40)
    @Column(name = "correo", nullable = false, length = 40, unique = true)
    private String correo;

    public AlumnoEntity() {}

    public AlumnoEntity(Integer idAlumno, EscuelaEntity escuela, String dni, String apellidos,
                        String nombres, LocalDate fechaNac, String direccion,
                        String telefono, String correo) {
        this.idAlumno  = idAlumno;
        this.escuela   = escuela;
        this.dni       = dni;
        this.apellidos = apellidos;
        this.nombres   = nombres;
        this.fechaNac  = fechaNac;
        this.direccion = direccion;
        this.telefono  = telefono;
        this.correo    = correo;
    }

    public Integer getIdAlumno() { return idAlumno; }
    public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }

    public EscuelaEntity getEscuela() { return escuela; }
    public void setEscuela(EscuelaEntity escuela) { this.escuela = escuela; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public LocalDate getFechaNac() { return fechaNac; }
    public void setFechaNac(LocalDate fechaNac) { this.fechaNac = fechaNac; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
