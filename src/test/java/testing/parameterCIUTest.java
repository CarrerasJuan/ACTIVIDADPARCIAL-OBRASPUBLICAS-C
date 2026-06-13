package testing;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RunWith(value = Parameterized.class)
public class parameterCIUTest {
    
    private String email;
    private boolean expected;

    public parameterCIUTest(String email, boolean expected) {
        this.email = email;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> tomarDatos() {
        return Arrays.asList(new Object[][] {
            {"juan@gmail.com", true},
            {"maria@hotmail.com", true},
            {"pedro@yahoo.com.ar", true},
            {"ana+test@dominio.org", true},
            {"a_b@web.com", true},
            {"juan", false},
            {"juan@", false},
            {"sinArroba.com", false},
            {"@dominio.com", false},
            {"juan@gmail", false},
            {"a@b.c", false},
            {"", false}
        });
    }

    public static boolean ValidarMail(String email) {
        Pattern pattern = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        Matcher mather = pattern.matcher(email);
        return mather.find();
    }

    @Test
    public void testValidarMail() {
        System.out.println("Email: " + email);
        boolean resultado = ValidarMail(email);
        assertEquals(expected, resultado);
    }
}
