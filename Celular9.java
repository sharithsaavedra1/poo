public class Celular9 {
    private String marca;
    private String modelo;
    private int bateria;

    public Celular9() {
        // valores por defecto
        this.marca = "desconocido";
        this.modelo = "desconocido";
        this.bateria = 0;
    }

    public void encender() {
        System.out.println("Celular9: ejecutando encender()");
    }

    public void tomarFoto() {
        System.out.println("Celular9: ejecutando tomarFoto()");
    }

    public void apagar() {
        System.out.println("Celular9: ejecutando apagar()");
    }

}