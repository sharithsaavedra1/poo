public class Televisor10 {
    private String marca;
    private int pulgadas;
    private boolean encendido;

    public Televisor10() {
        // valores por defecto
        this.marca = "desconocido";
        this.pulgadas = 0;
        this.encendido = false;
    }

    public void encender() {
        System.out.println("Televisor10: ejecutando encender()");
    }

    public void apagar() {
        System.out.println("Televisor10: ejecutando apagar()");
    }

    public void cambiarCanal() {
        System.out.println("Televisor10: ejecutando cambiarCanal()");
    }

}