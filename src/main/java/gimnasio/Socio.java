package gimnasio;

public class Socio {

    private final String numero;
    private final String nombre;
    private boolean cuotaAlDia;

    public Socio(String numero, String nombre, boolean cuotaAlDia) {
        this.numero = numero;
        this.nombre = nombre;
        this.cuotaAlDia = cuotaAlDia;
    }

    public String getNumero() {
        return numero;
    }
/* He añadido este comentari para tener el tercer commit*/
    public String getNombre() {
        return nombre;
    }

    public boolean tieneCuotaAlDia() {
        return cuotaAlDia;
    }

    public void pagarCuota() {
        this.cuotaAlDia = true;
    }
    public String describir() {
        return nombre + " (" + (cuotaAlDia ? "al día" : "pendiente") + ")";
    }
}
