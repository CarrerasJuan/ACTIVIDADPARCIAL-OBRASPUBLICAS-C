package testing;

import modelo.Ciudadano;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDate;

public class ciudadanoTest {
    
    static Ciudadano ciu;
    private int numTest;

    @BeforeClass
    public static void antesDeTodo() {
        ciu = new Ciudadano("Anonimus", 1212);
        System.out.println("INGRESO de ciudadano del bien");
    }

    @AfterClass
    public static void despuesDeTodo() {
        System.out.println(LocalDate.now().minusDays(1));
        System.out.println("Baches reparados, Ciudadanos Felices");
    }

    @Before
    public void antes() {
        System.out.println("========================================");
        numTest++;
        System.out.println("Test #" + numTest);
    }

    @After
    public void despues() {
        System.out.println("========================================");
    }

    @Test
    public void testValidarUsr() {
        System.out.println("Test 5: Validar Usuario");
        String contra = "123456";
        boolean resultado = ciu.validarPassword(Integer.parseInt(contra));
        assertTrue("La contrasena no deberia coincidir", resultado);
    }

    @Test
    public void testValidarEmail() {
        System.out.println("Test 6: Validar Email");
        String email = "test@email.com";
        boolean resultado = Ciudadano.validarEmail(email);
        assertTrue("El email deberia ser valido", resultado);
    }

    @Test
    public void testCambioPass() {
        System.out.println("Test 7: Cambio Password");
        Ciudadano usr = new Ciudadano("TestUser", 1212);
        String newPass = "1234";
        usr.cambioPassword(newPass);
        assertEquals(1234, usr.getPassword());
        System.out.println("Cambio de password exitoso");
    }

    @Test(timeout = 30)
    public void testDelay() throws Exception {
        System.out.println("Test 8: Delay");
        ciu.delay(45);
    }

    @Test
    public void testCiudadanosDiferentes() {
        System.out.println("Test 9: Ciudadanos Diferentes");
        Ciudadano c1 = new Ciudadano("Juan", 1111);
        Ciudadano c2 = new Ciudadano("Pedro", 2222);
        c1.ciudadanosDiferentes(c2);
        assertNotSame("misma persona", c1, c2);
    }
}
