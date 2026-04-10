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
    
    @Test
    void szyfrujJezeliDanePodstawowe() {
        Assertions.assertEquals("def", Szyfry.szyfrujCezarem("abc",3));
    }
    @Test
    void szyfrujJezeliZawijanie() {
        Assertions.assertEquals("abc", Szyfry.szyfrujCezarem("xyz", 3));
    }
    @Test
    void szyfrujJezeliOdszyfrowanie() {
        Assertions.assertEquals("abc", Szyfry.szyfrujCezarem("def", -3));
    }
    @Test
    void szyfrujJezeliKluczWiekszyOdAlfabetu() {
        Assertions.assertEquals("def", Szyfry.szyfrujCezarem("abc", 29));
    }
    @Test
    void szyfrujJezeliSpacjaWTekscie() {
        Assertions.assertEquals("cd ef", Szyfry.szyfrujCezarem("ab cd", 2));
    }
}