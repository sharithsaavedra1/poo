public class Gafas28 {
    private String color;
    private String tipo;
    private boolean graduadas;

    public Gafas28() {
        // valores por defecto
        this.color = "desconocido";
        this.tipo = "desconocido";
        this.graduadas = false;
    }

    public void poner() {
        System.out.println("Gafas28: ejecutando poner()");
    }

    public void limpiar() {
        System.out.println("Gafas28: ejecutando limpiar()");
    }

    public void guardar() {
        System.out.println("Gafas28: ejecutando guardar()");
    }

}