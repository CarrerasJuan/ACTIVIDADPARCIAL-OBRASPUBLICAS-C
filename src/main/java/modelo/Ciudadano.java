package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa un ciudadano que denuncia baches.
 */
public class Ciudadano {
    
    private String nombre;
    private int password;
    private String mail;
    private List<InformeRotura> informes;

    // Constructor con parametros
    public Ciudadano(String nombre, int password) {
        this.nombre = nombre;
        this.password = password;
        this.informes = new ArrayList<>();
    }

    // Constructor sin parametros
    public Ciudadano() {
        this.informes = new ArrayList<>();
    }

    /**
     * Valida el ingreso comparando la contrasena recibida con la guardada.
     * 
     * @param psw Contrasena a validar
     * @return true si la contrasena coincide
     */
    public boolean validarPassword(int psw) {
        return this.password == psw;
    }

    /**
     * Cambia la contrasena del ciudadano.
     * Convierte el string a entero y lo asigna.
     * 
     * @param newPass Nueva contrasena en formato String
     */
    public void cambioPassword(String newPass) {
        try {
            this.password = Integer.parseInt(newPass);
        } catch (NumberFormatException e) {
            System.out.println("Error: La contrasenia debe ser un numero valido");
        }
    }

    /**
     * Genera un delay en milisegundos.
     * 
     * @param mili Milisegundos de delay
     */
    public void delay(int mili) throws InterruptedException {
        Thread.sleep(mili);
    }

    /**
     * Compara si dos ciudadanos son diferentes.
     * 
     * @param c2 Otro ciudadano a comparar
     * @return true si son diferentes, false si son iguales
     */
    public boolean ciudadanosDiferentes(Ciudadano c2) {
        return !this.equals(c2);
    }

    /**
     * Valida si un email tiene formato correcto (contiene @ y . y menos de 20 caracteres).
     * 
     * @param email Email a validar
     * @return true si el email es valido
     */
    public static boolean validarEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.contains("@") && email.contains(".") && email.length() < 20;
    }

    /**
     * Agrega un informe de rotura al ciudadano.
     * 
     * @param informe El informe a agregar
     */
    public void addInforme(InformeRotura informe) {
        this.informes.add(informe);
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public List<InformeRotura> getInformes() {
        return informes;
    }

    public void setInformes(List<InformeRotura> informes) {
        this.informes = informes;
    }

    @Override
    public String toString() {
        return "Ciudadano{" +
                "nombre='" + nombre + '\'' +
                ", mail='" + mail + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ciudadano ciudadano = (Ciudadano) o;
        return password == ciudadano.password &&
               Objects.equals(nombre, ciudadano.nombre) &&
               Objects.equals(mail, ciudadano.mail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, password, mail);
    }
}
