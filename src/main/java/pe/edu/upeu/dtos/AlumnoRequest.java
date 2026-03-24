package pe.edu.upeu.dtos;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class AlumnoRequest {

    @NotNull(message = "escuelaId es obligatorio")
    private Integer escuelaId;

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 8, max = 8, message = "El DNI debe tener exactamente 8 caracteres")
    private String dni;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 40)
    private String apellidos;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 40)
    private String nombres;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha debe ser en el pasado")
    private LocalDate fechaNac;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 100)
    private String direccion;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 9, max = 9, message = "El teléfono debe tener exactamente 9 dígitos")
    private String telefono;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    @Size(max = 40)
    private String correo;

    public AlumnoRequest() {}

    public AlumnoRequest(Integer escuelaId, String dni, String apellidos, String nombres,
                         LocalDate fechaNac, String direccion, String telefono, String correo) {
        this.escuelaId = escuelaId;
        this.dni       = dni;
        this.apellidos = apellidos;
        this.nombres   = nombres;
        this.fechaNac  = fechaNac;
        this.direccion = direccion;
        this.telefono  = telefono;
        this.correo    = correo;
    }

    public Integer getEscuelaId() { return escuelaId; }
    public void setEscuelaId(Integer escuelaId) { this.escuelaId = escuelaId; }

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
