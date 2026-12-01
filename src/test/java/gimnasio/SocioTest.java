package gimnasio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SocioTest {
    private Socio lucia, pepa, martin;

    @ParameterizedTest(name = "el numero [{0}] no vale")
    @ValueSource(strings = {"", "   "})
    void numeroNoValidoLanzaExcepcionConMensaje(String numero) {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Socio(numero, "lucia", true)
        );

        assertEquals("El socio necesita un numero", ex.getMessage());

    }
}