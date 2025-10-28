public class Ventana6 {
    private String tipoVidrio;
    private String colorMarco;
    private boolean abierta;

    public Ventana6() {
        // valores por defecto
        this.tipoVidrio = "desconocido";
        this.colorMarco = "desconocido";
        this.abierta = false;
    }

    public void abrir() {
        System.out.println("Ventana6: ejecutando abrir()");
    }

    public void cerrar() {
        System.out.println("Ventana6: ejecutando cerrar()");
    }

    public void limpiar() {
        System.out.println("Ventana6: ejecutando limpiar()");
    }

}