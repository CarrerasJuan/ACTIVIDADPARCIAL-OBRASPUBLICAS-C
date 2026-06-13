package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un bache en la via publica.
 * Tiene composicion con Interseccion.
 */
public class Bache {
    
    private int idBache;
    private String tamaño;
    private String barrio;
    private int prioridad; // 1 a 5, 5 menos grave
    private String estado; // "sin reparar" / "reparado"
    private Interseccion interseccion; // COMPOSICION
    private List<InformeRotura> informes;

    // Constructor con parametros
    public Bache(int idBache, String tamaño, String barrio, int prioridad, String estado) {
        this.idBache = idBache;
        this.tamaño = tamaño;
        this.barrio = barrio;
        this.prioridad = prioridad;
        this.estado = estado;
        this.informes = new ArrayList<>();
    }

    // Constructor sin parametros
    public Bache() {
        this.informes = new ArrayList<>();
    }

    /**
     * Crea y agrega una nueva interseccion al bache (COMPOSICION).
     * 
     * @param calleA Primera calle de la interseccion
     * @param calleB Segunda calle de la interseccion
     * @param altura Altura de la interseccion
     * @return La interseccion creada
     */
    public Interseccion createInterseccion(String calleA, String calleB, int altura) {
        this.interseccion = new Interseccion(calleA, calleB, altura);
        return this.interseccion;
    }

    /**
     * Agrega una interseccion existente al bache.
     * 
     * @param interseccion La interseccion a agregar
     */
    public void addInterseccion(Interseccion interseccion) {
        this.interseccion = interseccion;
    }

    /**
     * Agrega un informe de rotura a este bache.
     * 
     * @param informe El informe a agregar
     */
    public void addInforme(InformeRotura informe) {
        this.informes.add(informe);
    }

    // Getters y Setters
    public int getIdBache() {
        return idBache;
    }

    public void setIdBache(int idBache) {
        this.idBache = idBache;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Interseccion getInterseccion() {
        return interseccion;
    }

    public void setInterseccion(Interseccion interseccion) {
        this.interseccion = interseccion;
    }

    public List<InformeRotura> getInformes() {
        return informes;
    }

    public void setInformes(List<InformeRotura> informes) {
        this.informes = informes;
    }

    @Override
    public String toString() {
        return "Bache{" +
                "idBache=" + idBache +
                ", tamaño='" + tamaño + '\'' +
                ", barrio='" + barrio + '\'' +
                ", prioridad=" + prioridad +
                ", estado='" + estado + '\'' +
                ", interseccion=" + interseccion +
                '}';
    }
}
