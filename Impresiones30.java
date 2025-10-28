public class Impresiones30 {
    private String tipoDocumento;
    private int cantidad;
    private String color;

    public Impresiones30() {
        // valores por defecto
        this.tipoDocumento = "desconocido";
        this.cantidad = 0;
        this.color = "desconocido";
    }

    public void imprimir() {
        System.out.println("Impresiones30: ejecutando imprimir()");
    }

    public void revisar() {
        System.out.println("Impresiones30: ejecutando revisar()");
    }

    public void entregar() {
        System.out.println("Impresiones30: ejecutando entregar()");
    }

}