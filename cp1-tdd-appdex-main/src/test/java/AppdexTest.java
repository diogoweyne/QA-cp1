// Diogo Paquete Weyne - RM558380
import org.example.Appdex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppdexTest {

    private Appdex appdex;

    @BeforeEach
    void setup() {
        appdex = new Appdex();
    }

    @Test
    void validaExcelente() {
        float resultado = appdex.calcularIndiceApp(554769, 0, 554769);
        Assertions.assertEquals(1, resultado, 0.01);
    }

    @Test
    void validaBom() {
        float resultado = appdex.calcularIndiceApp(493744, 0, 554769);
        Assertions.assertEquals(0.89, resultado, 0.01);
    }

    @Test
    void validaRazoavel() {
        float resultado = appdex.calcularIndiceApp(445000, 8724, 554769);
        Assertions.assertEquals(0.81, resultado, 0.01);
    }

    @Test
    void validaRuim() {
        float resultado = appdex.calcularIndiceApp(320000, 3532, 554769);
        Assertions.assertEquals(0.58, resultado, 0.01);
    }

    @Test
    void validaInaceitavel() {
        float resultado = appdex.calcularIndiceApp(221908, 400, 554769);
        Assertions.assertEquals(0.40, resultado, 0.01);
    }
}
