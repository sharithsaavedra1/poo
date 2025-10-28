public class AireAcondicionado11 {
    private String marca;
    private int temperatura;
    private boolean encendido;

    public AireAcondicionado11() {
        // valores por defecto
        this.marca = "desconocido";
        this.temperatura = 0;
        this.encendido = false;
    }

    public void encender() {
        System.out.println("AireAcondicionado11: ejecutando encender()");
    }

    public void apagar() {
        System.out.println("AireAcondicionado11: ejecutando apagar()");
    }

    public void ajustarTemperatura() {
        System.out.println("AireAcondicionado11: ejecutando ajustarTemperatura()");
    }

}