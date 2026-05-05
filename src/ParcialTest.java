import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ParcialTest {

    private Parcial p;

    @BeforeEach
    void setUp() {
        p = new Parcial();
    }

    @Test
    void testPotenciaNormal() {
        assertEquals(8, p.potencia(2, 3));
    }

    @Test
    void testBasePositivaExponenteCero() {
        assertEquals(1, p.potencia(5, 0));
    }

    @Test
    void testExponenteNegativo() {
        assertThrows(IllegalArgumentException.class, () -> p.potencia(2, -1));
    }

    @Test
    void testIndefinido() {
        assertThrows(IllegalArgumentException.class, () -> p.potencia(0, 0));
    }

    @Test
    void testOverflow() {
        assertThrows(ArithmeticException.class, () -> p.potencia(2, 31));
    }

    @Test
    void testBaseNegativa() {
        assertEquals(-8, p.potencia(-2, 3)); // Como por ejemplo (-2)^3 = -8
        assertEquals(4, p.potencia(-2, 2));  // y acp en el otro caso (-2)^2 = 4
    }

    @Test
    void testBaseUno() {
        assertEquals(1, p.potencia(1, 100)); // 1^n = 1
    }

    @Test
    void testLimiteMaximo() {
        assertEquals(2147483647, p.potencia(Integer.MAX_VALUE, 1));
    }
}