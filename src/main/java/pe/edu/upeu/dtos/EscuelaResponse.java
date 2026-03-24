package pe.edu.upeu.dtos;

public class EscuelaResponse {

    private Integer id;
    private String nombre;
    private int totalAlumnos;

    public EscuelaResponse() {}

    public EscuelaResponse(Integer id, String nombre, int totalAlumnos) {
        this.id = id;
        this.nombre = nombre;
        this.totalAlumnos = totalAlumnos;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getTotalAlumnos() { return totalAlumnos; }
    public void setTotalAlumnos(int totalAlumnos) { this.totalAlumnos = totalAlumnos; }
}
