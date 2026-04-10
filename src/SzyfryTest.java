import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfryTest {

    @Test
    void szyfrujJezeliPuste() {
        Assertions.assertEquals("", Szyfry.szyfruj(""));
    }
    @Test
    void szyfrujJezelijednaLitera() {
        Assertions.assertEquals("x", Szyfry.szyfruj("x"));
    }
    @Test
    void szyfrujJezeliPazystaIloscLiter() {
        Assertions.assertEquals("atam", Szyfry.szyfruj("tama"));
    }
    @Test
    void szyfrujJezeliNiepazystaIloscLiter() {
        Assertions.assertEquals("odemk", Szyfry.szyfruj("domek"));
    }

}