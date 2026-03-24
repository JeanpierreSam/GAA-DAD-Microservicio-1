package pe.edu.upeu.dtos;

import java.time.LocalDate;

public class AlumnoResponse {

    private Integer idAlumno;
    private Integer escuelaId;
    private String escuelaNombre;
    private String dni;
    private String apellidos;
    private String nombres;
    private LocalDate fechaNac;
    private String direccion;
    private String telefono;
    private String correo;

    public AlumnoResponse() {}

    public AlumnoResponse(Integer idAlumno, Integer escuelaId, String escuelaNombre,
                          String dni, String apellidos, String nombres, LocalDate fechaNac,
                          String direccion, String telefono, String correo) {
        this.idAlumno      = idAlumno;
        this.escuelaId     = escuelaId;
        this.escuelaNombre = escuelaNombre;
        this.dni           = dni;
        this.apellidos     = apellidos;
        this.nombres       = nombres;
        this.fechaNac      = fechaNac;
        this.direccion     = direccion;
        this.telefono      = telefono;
        this.correo        = correo;
    }

    public Integer getIdAlumno() { return idAlumno; }
    public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }

    public Integer getEscuelaId() { return escuelaId; }
    public void setEscuelaId(Integer escuelaId) { this.escuelaId = escuelaId; }

    public String getEscuelaNombre() { return escuelaNombre; }
    public void setEscuelaNombre(String escuelaNombre) { this.escuelaNombre = escuelaNombre; }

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
