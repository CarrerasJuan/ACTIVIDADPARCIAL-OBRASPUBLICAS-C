package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase controladora principal del sistema de Obras Publicas.
 * Gestiona ciudadanos, baches, informes, pedidos y brigadas.
 */
public class Sistema {
    
    private List<Ciudadano> ciudadanos;
    private List<Bache> baches;
    private List<InformeRotura> informes;
    private List<PedidoObra> pedidos;
    private List<Brigada> brigadas;
    private List<Trabajador> trabajadores;

    // Constructor
    public Sistema() {
        this.ciudadanos = new ArrayList<>();
        this.baches = new ArrayList<>();
        this.informes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
        this.brigadas = new ArrayList<>();
        this.trabajadores = new ArrayList<>();
    }

    // ==================== METODOS DE NEGOCIO ====================

    /**
     * Busca un ciudadano por nombre.
     * 
     * @param nombre Nombre del ciudadano a buscar
     * @return El ciudadano encontrado o null si no existe
     */
    public Ciudadano buscarCiudadano(String nombre) {
        for (Ciudadano c : ciudadanos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Verifica si una interseccion ya esta registrada en algun bache.
     * 
     * @param calleA Primera calle
     * @param calleB Segunda calle
     * @param altura Altura
     * @return true si la interseccion ya existe
     */
    public boolean verificarInterseccion(String calleA, String calleB, int altura) {
        for (Bache b : baches) {
            Interseccion inter = b.getInterseccion();
            if (inter != null &&
                inter.getCalleA().equalsIgnoreCase(calleA) &&
                inter.getCalleB().equalsIgnoreCase(calleB) &&
                inter.getAltura() == altura) {
                return true;
            }
        }
        return false;
    }

    /**
     * Genera un informe de rotura para un bache.
     * Si el ciudadano no existe, lo registra.
     * 
     * @param ciudadanoNombre Nombre del ciudadano
     * @param ciudadanoMail Mail del ciudadano
     * @param bache Bache denunciado
     * @param problema Descripcion del problema
     * @param codUrgencia Codigo de urgencia
     * @return El informe generado
     */
    public InformeRotura generarInformeRotura(String ciudadanoNombre, String ciudadanoMail,
                                               Bache bache, String problema, int codUrgencia) {
        // Buscar o crear ciudadano
        Ciudadano ciudadano = buscarCiudadano(ciudadanoNombre);
        if (ciudadano == null) {
            ciudadano = new Ciudadano(ciudadanoNombre, 0);
            ciudadano.setMail(ciudadanoMail);
            ciudadanos.add(ciudadano);
        }

        // Crear informe
        int codInf = informes.size() + 1;
        InformeRotura informe = new InformeRotura(codInf, LocalDate.now(), 
                                                   problema, codUrgencia, bache, ciudadano);
        
        // Agregar a las listas
        informes.add(informe);
        bache.addInforme(informe);
        ciudadano.addInforme(informe);

        return informe;
    }

    /**
     * Genera un pedido de obra a partir de un informe de rotura.
     * 
     * @param informe Informe de rotura
     * @param ubicacion Ubicacion del bache
     * @param tamaño Tamaño del bache
     * @return El pedido de obra generado
     */
    public PedidoObra generarPedidoObra(InformeRotura informe, String ubicacion, String tamaño) {
        int numPedido = pedidos.size() + 1;
        PedidoObra pedido = informe.generarPedidoObra(numPedido, ubicacion, tamaño);
        pedidos.add(pedido);
        return pedido;
    }

    /**
     * Asigna una brigada libre a un pedido de obra.
     * 
     * @param pedido El pedido de obra
     * @return La brigada asignada o null si no hay brigadas libres
     */
    public Brigada asignarBrigada(PedidoObra pedido) {
        for (Brigada brigada : brigadas) {
            if (brigada.estaLibre() && brigada.estaCompleta()) {
                pedido.setBrigada(brigada);
                brigada.marcarOcupada();
                return brigada;
            }
        }
        return null;
    }

    /**
     * Registra la reparacion de un bache.
     * 
     * @param pedido El pedido de obra completado
     * @param fechaReparacion Fecha efectiva de reparacion
     * @param observaciones Observaciones del trabajo
     */
    public void registrarReparacion(PedidoObra pedido, LocalDate fechaReparacion, 
                                    String observaciones) {
        if (pedido != null && pedido.getBrigada() != null) {
            pedido.setFechaReparacion(fechaReparacion);
            pedido.setObservaciones(observaciones);
            
            // Liberar brigada
            pedido.getBrigada().marcarLibre();
            
            // Actualizar estado del bache
            // Buscar el informe asociado al pedido
            for (InformeRotura informe : informes) {
                if (informe.getPedidoReparacion() != null && 
                    informe.getPedidoReparacion().equals(pedido)) {
                    informe.getBache().setEstado("reparado");
                    break;
                }
            }
        }
    }

    /**
     * Registra un nuevo ciudadano en el sistema.
     * 
     * @param ciudadano El ciudadano a registrar
     */
    public void registrarCiudadano(Ciudadano ciudadano) {
        ciudadanos.add(ciudadano);
    }

    /**
     * Registra un nuevo bache en el sistema.
     * 
     * @param bache El bache a registrar
     */
    public void registrarBache(Bache bache) {
        baches.add(bache);
    }

    /**
     * Registra una nueva brigada en el sistema.
     * 
     * @param brigada La brigada a registrar
     */
    public void registrarBrigada(Brigada brigada) {
        brigadas.add(brigada);
    }

    /**
     * Registra un nuevo trabajador en el sistema.
     * 
     * @param trabajador El trabajador a registrar
     */
    public void registrarTrabajador(Trabajador trabajador) {
        trabajadores.add(trabajador);
    }

    // ==================== METODOS DE LISTADO ====================

    /**
     * Lista todos los informes realizados por un ciudadano específico.
     * 
     * @param nombreCiudadano Nombre del ciudadano
     * @return Lista de informes del ciudadano
     */
    public List<InformeRotura> informesPorCiudadano(String nombreCiudadano) {
        return informes.stream()
                .filter(i -> i.getCiudadano().getNombre().equalsIgnoreCase(nombreCiudadano))
                .collect(Collectors.toList());
    }

    /**
     * Lista todos los informes que no tienen un pedido de obra asignado.
     * 
     * @return Lista de informes sin pedido
     */
    public List<InformeRotura> informesSinPedidos() {
        return informes.stream()
                .filter(i -> !i.tienePedidoAsignado())
                .collect(Collectors.toList());
    }

    /**
     * Lista las brigadas que estan ociosas (libres).
     * 
     * @return Lista de brigadas ociosas
     */
    public List<Brigada> informeBrigadasOciosas() {
        return brigadas.stream()
                .filter(Brigada::estaLibre)
                .collect(Collectors.toList());
    }

    /**
     * Lista los pedidos de obra asignados a una brigada específica.
     * 
     * @param nombreBrigada Nombre de la brigada
     * @return Lista de pedidos de la brigada
     */
    public List<PedidoObra> pedidosPorBrigada(String nombreBrigada) {
        return pedidos.stream()
                .filter(p -> p.getBrigada() != null && 
                             p.getBrigada().getNombre().equalsIgnoreCase(nombreBrigada))
                .collect(Collectors.toList());
    }

    /**
     * Lista todos los baches que estan sin reparar.
     * 
     * @return Lista de baches sin reparar
     */
    public List<Bache> bachesSinReparar() {
        return baches.stream()
                .filter(b -> "sin reparar".equalsIgnoreCase(b.getEstado()))
                .collect(Collectors.toList());
    }

    /**
     * Lista los trabajadores de una brigada específica.
     * 
     * @param nombreBrigada Nombre de la brigada
     * @return Lista de trabajadores de la brigada
     */
    public List<Trabajador> trabajadoresPorBrigada(String nombreBrigada) {
        for (Brigada b : brigadas) {
            if (b.getNombre().equalsIgnoreCase(nombreBrigada)) {
                List<Trabajador> todos = new ArrayList<>(b.getTrabajadores());
                if (b.getJefe() != null) {
                    todos.add(b.getJefe());
                }
                return todos;
            }
        }
        return new ArrayList<>();
    }

    /**
     * Lista los informes ordenados por prioridad (urgencia).
     * 
     * @return Lista de informes ordenados por urgencia
     */
    public List<InformeRotura> informesPorPrioridad() {
        List<InformeRotura> copia = new ArrayList<>(informes);
        copia.sort(Comparator.comparingInt(InformeRotura::getCodUrgencia));
        return copia;
    }

    // Getters y Setters
    public List<Ciudadano> getCiudadanos() {
        return ciudadanos;
    }

    public List<Bache> getBaches() {
        return baches;
    }

    public List<InformeRotura> getInformes() {
        return informes;
    }

    public List<PedidoObra> getPedidos() {
        return pedidos;
    }

    public List<Brigada> getBrigadas() {
        return brigadas;
    }

    public List<Trabajador> getTrabajadores() {
        return trabajadores;
    }

    @Override
    public String toString() {
        return "Sistema{" +
                "ciudadanos=" + ciudadanos.size() +
                ", baches=" + baches.size() +
                ", informes=" + informes.size() +
                ", pedidos=" + pedidos.size() +
                ", brigadas=" + brigadas.size() +
                '}';
    }
}
