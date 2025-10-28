public class Impresora24 {
    private String marca;
    private String tipo;
    private boolean encendida;

    public Impresora24() {
        // valores por defecto
        this.marca = "desconocido";
        this.tipo = "desconocido";
        this.encendida = false;
    }

    public void imprimir() {
        System.out.println("Impresora24: ejecutando imprimir()");
    }

    public void escanear() {
        System.out.println("Impresora24: ejecutando escanear()");
    }

    public void apagar() {
        System.out.println("Impresora24: ejecutando apagar()");
    }

}