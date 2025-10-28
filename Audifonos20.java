public class Audifonos20 {
    private String marca;
    private String tipo;
    private boolean inalambricos;

    public Audifonos20() {
        // valores por defecto
        this.marca = "desconocido";
        this.tipo = "desconocido";
        this.inalambricos = false;
    }

    public void reproducirSonido() {
        System.out.println("Audifonos20: ejecutando reproducirSonido()");
    }

    public void conectar() {
        System.out.println("Audifonos20: ejecutando conectar()");
    }

    public void apagar() {
        System.out.println("Audifonos20: ejecutando apagar()");
    }

}