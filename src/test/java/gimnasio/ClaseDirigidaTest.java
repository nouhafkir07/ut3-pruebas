package gimnasio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.ValueSources;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {
    private ClaseDirigida boxing;
    private Socio lucia, pepa, martin;

    @BeforeEach
    void prepararGymnasio (){
        boxing = new ClaseDirigida("Boxing", 2);
        lucia = new Socio("02", "Lucia", true);
        pepa = new Socio("03", "Pepa", true);
        martin = new Socio("04", "Martin", false);
    }

    @Test
    @DisplayName("No se puede inscribir cuando no hay sitio")
    void noSePuedeInscribirSiNoHaySitio (){


        boxing.inscribir(lucia);
        boxing.inscribir(pepa);

        assertTrue(boxing.estaLlena(), "La clase ya esta llena");
    }
    @Test
    @DisplayName("No se puede inscribir a un socio que ya esta inscrito")
    void noSePuedeInscribirUnSocioQueHaSidoInscritoAntes(){


        boxing.estaInscrito(lucia);
        boxing.inscribir(lucia);

        assertTrue(boxing.estaInscrito(lucia));
    }
    @Test
    @DisplayName("Solamente se pueden inscribir socios con la cuota al dia")
    void noSePuedeInscribirUnSocioConLaCuotaPendiente (){

        boxing.inscribir(lucia);
        boxing.inscribir(pepa);
        boxing.inscribir(martin);

        assertFalse(boxing.inscribir(martin),"No se puede inscribir un socio con la cuota pendiente");
    }
    @Test
    @DisplayName("Se puede inscribir cuando hay sitio, el socio no esta ya inscrito y si la cuota es al dia")
    void sePuedeInscribriSiCumpleLasTresCondiciones (){

        boxing.inscribir(pepa);
        boxing.inscribir(lucia);


        assertEquals(boxing.plazasLibres(), 0);
    }
    @Test
    @DisplayName("Cada prueba parte de una clase vacía")
    void cadaPruebaParteDeCero() {
        assertEquals(2, boxing.plazasLibres());
    }


    @ParameterizedTest(name = "un aforo de {0} no vale")
    @ValueSource(ints = {0, -1, -5})
    @DisplayName("No se puede crear una clase con aforo no positivo")
    void aforoNoValidoLanzaExcepcion(int aforo) {
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Boxing", aforo));
    }
    @ParameterizedTest(name = "aforo {0} con {1} inscritos deja {2} plazas")
    @CsvSource({
            "3, 0, 3",
            "3, 1, 2",
            "3, 3, 0",
            "5, 2, 3",
            "1, 1, 0",
            "5, 3, 2",
            "2, 3, 0"
    })
    @DisplayName("Las plazas libres son el aforo menos los inscritos")
    void plazasLibresSegunInscritos(int aforo, int inscritos, int plazasEsperadas) {
        ClaseDirigida boxing = new ClaseDirigida("Boxing", aforo);
        for (int i = 1; i <= inscritos; i++) {
            boxing.inscribir(new Socio("S-" + i, "Socio " + i, true));
        }
        assertEquals(plazasEsperadas, boxing.plazasLibres());
    }
    @ParameterizedTest(name = "el nombre [{0}] no vale")
    @ValueSource(strings = {"", "   "})
    void nombreNoValidoLanzaExcepcion(String nombre) {
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("", 2));
    }
    @Test
    @DisplayName("El mensaje del aforo dice qué regla se ha roto")
    void mensajeDelAforoNoValido() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> new ClaseDirigida("Boxing", 0));

        assertEquals("El aforo debe ser mayor que cero", ex.getMessage());
    }

    @Test
    @DisplayName("El mensaje del nombre dice qué regla se ha roto")
    void mensajeDelNombreNoValido(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("   ", 2));
        assertEquals("La clase necesita un nombre", ex.getMessage());
    }
/*
    @Test
    void conLosDosDatosMalAvisaDelNombre() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ClaseDirigida("", 0));
        assertTrue(ex.getMessage().contains("nombre"));
    }*/
    @ParameterizedTest(name = "nombre [{0}] y aforo {1} /> mensaje sobre el {2}")
    @CsvSource({"Boxing,  0, aforo", "Boxing, -3, aforo", "'', 5, nombre", "'   ',     5, nombre"})
    void cadaDatoNoValidoTieneSuMensaje(String nombre, int aforo, String fragmentoEsperado) {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ClaseDirigida(nombre, aforo));
        assertTrue(ex.getMessage().contains(fragmentoEsperado),
                "El mensaje tendría que hablar del " + fragmentoEsperado
                        + ", y dice: " + ex.getMessage());
    }
    //He añadido este pequeño cambio pero no me sale en el git
    @Test
    @DisplayName("Un socio con la cuota sin pagar no entra")
    void socioSinPagarLaCuota(){
        Socio Juan = new Socio("S-55", "Juan", false);
        boolean inscrito = boxing.inscribir(Juan);
        assertFalse(inscrito);
    }

}