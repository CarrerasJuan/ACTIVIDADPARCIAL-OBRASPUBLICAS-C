package modelo;

/**
 * Representa un trabajador que forma parte de una brigada.
 */
public class Trabajador {
    
    private int id;
    private String nombre;
    private String puesto;
    private String estado; // "libre" u "ocupado"

    // Constructor con parametros
    public Trabajador(int id, String nombre, String puesto, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.estado = estado;
    }

    // Constructor sin parametros
    public Trabajador() {
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Trabajador{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", puesto='" + puesto + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
