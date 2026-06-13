package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una brigada de reparacion compuesta por un jefe y 3 trabajadores.
 */
public class Brigada {
    
    private int numero;
    private String nombre; // Alfa, Delta, Bravo, RicoChet
    private int cantTrabajadores;
    private String equipamiento;
    private String materiales;
    private JefeBrigada jefe;
    private List<Trabajador> trabajadores;

    // Constructor con parametros
    public Brigada(int numero, String nombre, int cantTrabajadores, 
                   String equipamiento, String materiales, JefeBrigada jefe) {
        this.numero = numero;
        this.nombre = nombre;
        this.cantTrabajadores = cantTrabajadores;
        this.equipamiento = equipamiento;
        this.materiales = materiales;
        this.jefe = jefe;
        this.trabajadores = new ArrayList<>();
    }

    // Constructor sin parametros
    public Brigada() {
        this.trabajadores = new ArrayList<>();
    }

    /**
     * Agrega un trabajador a la brigada (maximo 3).
     * 
     * @param trabajador El trabajador a agregar
     * @return true si se agrego correctamente, false si ya hay 3 trabajadores
     */
    public boolean addTrabajador(Trabajador trabajador) {
        if (trabajadores.size() < 3) {
            trabajadores.add(trabajador);
            return true;
        }
        return false;
    }

    /**
     * Verifica si la brigada esta completa (1 jefe + 3 trabajadores).
     * 
     * @return true si esta completa
     */
    public boolean estaCompleta() {
        return jefe != null && trabajadores.size() == 3;
    }

    /**
     * Marca toda la brigada como ocupada.
     */
    public void marcarOcupada() {
        if (jefe != null) {
            jefe.setEstado("ocupado");
        }
        for (Trabajador t : trabajadores) {
            t.setEstado("ocupado");
        }
    }

    /**
     * Marca toda la brigada como libre.
     */
    public void marcarLibre() {
        if (jefe != null) {
            jefe.setEstado("libre");
        }
        for (Trabajador t : trabajadores) {
            t.setEstado("libre");
        }
    }

    /**
     * Verifica si la brigada esta libre (todos sus miembros libres).
     * 
     * @return true si todos estan libres
     */
    public boolean estaLibre() {
        if (jefe != null && !"libre".equals(jefe.getEstado())) {
            return false;
        }
        for (Trabajador t : trabajadores) {
            if (!"libre".equals(t.getEstado())) {
                return false;
            }
        }
        return true;
    }

    // Getters y Setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantTrabajadores() {
        return cantTrabajadores;
    }

    public void setCantTrabajadores(int cantTrabajadores) {
        this.cantTrabajadores = cantTrabajadores;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    public void setEquipamiento(String equipamiento) {
        this.equipamiento = equipamiento;
    }

    public String getMateriales() {
        return materiales;
    }

    public void setMateriales(String materiales) {
        this.materiales = materiales;
    }

    public JefeBrigada getJefe() {
        return jefe;
    }

    public void setJefe(JefeBrigada jefe) {
        this.jefe = jefe;
    }

    public List<Trabajador> getTrabajadores() {
        return trabajadores;
    }

    public void setTrabajadores(List<Trabajador> trabajadores) {
        this.trabajadores = trabajadores;
    }

    @Override
    public String toString() {
        return "Brigada{" +
                "numero=" + numero +
                ", nombre='" + nombre + '\'' +
                ", cantTrabajadores=" + cantTrabajadores +
                ", equipamiento='" + equipamiento + '\'' +
                ", materiales='" + materiales + '\'' +
                ", jefe=" + jefe +
                ", trabajadores=" + trabajadores +
                '}';
    }
}
