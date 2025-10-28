public class AntenasWifi14 {
    private String marca;
    private String alcance;
    private boolean encendida;

    public AntenasWifi14() {
        // valores por defecto
        this.marca = "desconocido";
        this.alcance = "desconocido";
        this.encendida = false;
    }

    public void transmitir() {
        System.out.println("AntenasWifi14: ejecutando transmitir()");
    }

    public void apagar() {
        System.out.println("AntenasWifi14: ejecutando apagar()");
    }

    public void reiniciar() {
        System.out.println("AntenasWifi14: ejecutando reiniciar()");
    }

}