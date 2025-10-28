public class Teclados18 {
    private String marca;
    private String tipo;
    private boolean iluminado;

    public Teclados18() {
        // valores por defecto
        this.marca = "desconocido";
        this.tipo = "desconocido";
        this.iluminado = false;
    }

    public void escribir() {
        System.out.println("Teclados18: ejecutando escribir()");
    }

    public void conectar() {
        System.out.println("Teclados18: ejecutando conectar()");
    }

    public void limpiar() {
        System.out.println("Teclados18: ejecutando limpiar()");
    }

}