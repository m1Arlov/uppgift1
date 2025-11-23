import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LogikklassTest {
    private Logikklass logik;

    @BeforeEach
    public void setup() {
        logik = new Logikklass();
    }

    @Test
    public void testAntalRader() {
        logik.laggTillRad("HejHej");
        logik.laggTillRad("Hur går det");
        assertEquals(2, logik.getAntalRader(), "Antalet rader ska vara 2");
    }

    @Test
    public void testAntalTecken() {
        logik.laggTillRad("HejHej");
        logik.laggTillRad("Hur är det");
        assertEquals(10, logik.getAntalTecken(), "Antalet tecken ska vara 10");
    }

    @Test
    public void testNollstall() {
        logik.laggTillRad("Test");
        logik.nollstall();
        assertEquals(0, logik.getAntalRader(), "Räknaren för rader ska vara 0 efter nollställning");
        assertEquals(0, logik.getAntalTecken(), "Räknaren för tecken ska vara 0 efter nollställning");
    }
}