package modelo;

import java.time.LocalDate;

/**
 * Representa el jefe de una brigada. Hereda de Trabajador.
 * Tiene la responsabilidad de informar reparaciones y agregar fecha final.
 */
public class JefeBrigada extends Trabajador {

    // Constructor con parametros
    public JefeBrigada(int id, String nombre, String puesto, String estado) {
        super(id, nombre, puesto, estado);
    }

    // Constructor sin parametros
    public JefeBrigada() {
    }

    /**
     * Informa al sistema que la reparacion ha finalizado.
     * Carga fecha efectiva y observaciones en el pedido de obra.
     * 
     * @param pedido El pedido de obra finalizado
     * @param fechaReparacion Fecha efectiva de reparacion
     * @param observaciones Observaciones del trabajo realizado
     */
    public void informarReparacion(PedidoObra pedido, LocalDate fechaReparacion, String observaciones) {
        if (pedido != null) {
            pedido.setFechaReparacion(fechaReparacion);
            pedido.setObservaciones(observaciones);
            
            // Actualizar estado del bache como "reparado"
            if (pedido.getBrigada() != null) {
                // Liberar brigada
                liberarBrigada(pedido.getBrigada());
            }
        }
    }

    /**
     * Agrega la fecha final de la obra al pedido.
     * 
     * @param pedido El pedido de obra
     * @param fechaFinal La fecha final de la obra
     */
    public void agregarFechaFinal(PedidoObra pedido, LocalDate fechaFinal) {
        if (pedido != null) {
            pedido.setFechaReparacion(fechaFinal);
        }
    }

    /**
     * Libera la brigada asignada, cambiando el estado de todos sus trabajadores a "libre".
     * 
     * @param brigada La brigada a liberar
     */
    private void liberarBrigada(Brigada brigada) {
        this.setEstado("libre");
        for (Trabajador t : brigada.getTrabajadores()) {
            t.setEstado("libre");
        }
    }

    @Override
    public String toString() {
        return "JefeBrigada{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", puesto='" + getPuesto() + '\'' +
                ", estado='" + getEstado() + '\'' +
                '}';
    }
}
