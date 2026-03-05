
package pruebas;
import com.mycompany.pruebasunitarias.Calculadora;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TestCalculadora {
    @Test
    public void testCuadradoPositivo(){
        Calculadora calc = new Calculadora();
        assertEquals(25.0,calc.cuadrado(5),0.000000001);
    }
    
}
