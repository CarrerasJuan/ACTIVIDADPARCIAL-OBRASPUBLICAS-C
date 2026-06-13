package modelo;

import java.time.LocalDate;

/**
 * Representa un pedido de obra para reparar un bache.
 */
public class PedidoObra {
    
    private int numPedido;
    private String ubicacion;
    private String tamaño;
    private LocalDate fechaCreacion;
    private LocalDate fechaReparacion; // null al inicio
    private String observaciones;
    private Brigada brigada;

    // Constructor con parametros
    public PedidoObra(int numPedido, String ubicacion, String tamaño, 
                      LocalDate fechaCreacion, String observaciones) {
        this.numPedido = numPedido;
        this.ubicacion = ubicacion;
        this.tamaño = tamaño;
        this.fechaCreacion = fechaCreacion;
        this.fechaReparacion = null; // null al inicio
        this.observaciones = observaciones;
    }

    // Constructor sin parametros
    public PedidoObra() {
    }

    /**
     * Verifica si el pedido esta asignado a una brigada.
     * 
     * @return true si tiene brigada asignada
     */
    public boolean tieneBrigadaAsignada() {
        return this.brigada != null;
    }

    /**
     * Verifica si el pedido esta reparado (tiene fecha de reparacion).
     * 
     * @return true si tiene fecha de reparacion
     */
    public boolean estaReparado() {
        return this.fechaReparacion != null;
    }

    // Getters y Setters
    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDate getFechaReparacion() {
        return fechaReparacion;
    }

    public void setFechaReparacion(LocalDate fechaReparacion) {
        this.fechaReparacion = fechaReparacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Brigada getBrigada() {
        return brigada;
    }

    public void setBrigada(Brigada brigada) {
        this.brigada = brigada;
    }

    @Override
    public String toString() {
        return "PedidoObra{" +
                "numPedido=" + numPedido +
                ", ubicacion='" + ubicacion + '\'' +
                ", tamaño='" + tamaño + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", fechaReparacion=" + fechaReparacion +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
