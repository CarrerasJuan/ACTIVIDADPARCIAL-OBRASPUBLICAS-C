package modelo;

/**
 * Representa la interseccion de dos calles donde se ubica un bache.
 * Composicion dentro de Bache.
 */
public class Interseccion {
    
    private String calleA;
    private String calleB;
    private int altura;

    // Constructor con parametros
    public Interseccion(String calleA, String calleB, int altura) {
        this.calleA = calleA;
        this.calleB = calleB;
        this.altura = altura;
    }

    // Constructor sin parametros
    public Interseccion() {
    }

    // Getters y Setters
    public String getCalleA() {
        return calleA;
    }

    public void setCalleA(String calleA) {
        this.calleA = calleA;
    }

    public String getCalleB() {
        return calleB;
    }

    public void setCalleB(String calleB) {
        this.calleB = calleB;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "Interseccion{" +
                "calleA='" + calleA + '\'' +
                ", calleB='" + calleB + '\'' +
                ", altura=" + altura +
                '}';
    }
}
