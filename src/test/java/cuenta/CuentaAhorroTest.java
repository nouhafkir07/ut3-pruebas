package cuenta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {
    @Test
    void alIngresarElSaldoAumenta() {
        CuentaAhorro miCuenta = new CuentaAhorro("Pepa", 100);

        miCuenta.ingresar(50);

        assertEquals(150, miCuenta.getSaldo());
    }

    @Test
    void noPuedoCrearUnaCuentaConSaldoNegativo(){
      CuentaAhorro miCuenta = new CuentaAhorro("Pepa", 0);
      assertThrows(IllegalArgumentException.class,() -> new CuentaAhorro("Pepa", -10) );
    }
    @Test
    void elIngresoDebeSerMayorQueCero(){
        CuentaAhorro miCuenta = new CuentaAhorro("Pepa", 0);
        assertThrows(IllegalArgumentException.class, () -> miCuenta.ingresar(0));

    }@Test
    void devolverElTitularCorrecto(){
        CuentaAhorro miCuenta = new CuentaAhorro("Pepa", 500);
        assertEquals("Pepa", miCuenta.getTitular());
    }



}
