package modelo;

import java.time.LocalDate;

/**
 * Representa un informe de rotura de un bache.
 * Vincula un bache con un ciudadano y opcionalmente con un pedido de obra.
 */
public class InformeRotura {
    
    private int codInf;
    private LocalDate fechaInforme;
    private String problema;
    private int codUrgencia;
    private Bache bache;
    private Ciudadano ciudadano;
    private PedidoObra pedidoReparacion; // null al inicio

    // Constructor con parametros
    public InformeRotura(int codInf, LocalDate fechaInforme, String problema, 
                         int codUrgencia, Bache bache, Ciudadano ciudadano) {
        this.codInf = codInf;
        this.fechaInforme = fechaInforme;
        this.problema = problema;
        this.codUrgencia = codUrgencia;
        this.bache = bache;
        this.ciudadano = ciudadano;
        this.pedidoReparacion = null; // null al inicio
    }

    // Constructor sin parametros
    public InformeRotura() {
    }

    /**
     * Genera un pedido de obra a partir de este informe.
     * 
     * @param numPedido Numero del pedido
     * @param ubicacion Ubicacion del bache
     * @param tamaño Tamaño del bache
     * @return El pedido de obra generado
     */
    public PedidoObra generarPedidoObra(int numPedido, String ubicacion, String tamaño) {
        PedidoObra pedido = new PedidoObra(numPedido, ubicacion, tamaño, 
                                           LocalDate.now(), "");
        this.pedidoReparacion = pedido;
        return pedido;
    }

    /**
     * Verifica si el informe tiene un pedido de obra asignado.
     * 
     * @return true si tiene pedido asignado
     */
    public boolean tienePedidoAsignado() {
        return this.pedidoReparacion != null;
    }

    // Getters y Setters
    public int getCodInf() {
        return codInf;
    }

    public void setCodInf(int codInf) {
        this.codInf = codInf;
    }

    public LocalDate getFechaInforme() {
        return fechaInforme;
    }

    public void setFechaInforme(LocalDate fechaInforme) {
        this.fechaInforme = fechaInforme;
    }

    public String getProblema() {
        return problema;
    }

    public void setProblema(String problema) {
        this.problema = problema;
    }

    public int getCodUrgencia() {
        return codUrgencia;
    }

    public void setCodUrgencia(int codUrgencia) {
        this.codUrgencia = codUrgencia;
    }

    public Bache getBache() {
        return bache;
    }

    public void setBache(Bache bache) {
        this.bache = bache;
    }

    public Ciudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    public PedidoObra getPedidoReparacion() {
        return pedidoReparacion;
    }

    public void setPedidoReparacion(PedidoObra pedidoReparacion) {
        this.pedidoReparacion = pedidoReparacion;
    }

    @Override
    public String toString() {
        return "InformeRotura{" +
                "codInf=" + codInf +
                ", fechaInforme=" + fechaInforme +
                ", problema='" + problema + '\'' +
                ", codUrgencia=" + codUrgencia +
                ", bache=" + bache +
                ", ciudadano=" + ciudadano +
                ", tienePedido=" + (pedidoReparacion != null) +
                '}';
    }
}
