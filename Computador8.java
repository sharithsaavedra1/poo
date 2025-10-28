public class Computador8 {
    private String marca;
    private String memoriaRam;
    private String procesador;

    public Computador8() {
        // valores por defecto
        this.marca = "desconocido";
        this.memoriaRam = "desconocido";
        this.procesador = "desconocido";
    }

    public void encender() {
        System.out.println("Computador8: ejecutando encender()");
    }

    public void apagar() {
        System.out.println("Computador8: ejecutando apagar()");
    }

    public void ejecutarPrograma() {
        System.out.println("Computador8: ejecutando ejecutarPrograma()");
    }

}