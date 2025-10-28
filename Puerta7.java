public class Puerta7 {
    private String material;
    private String color;
    private boolean cerrada;

    public Puerta7() {
        // valores por defecto
        this.material = "desconocido";
        this.color = "desconocido";
        this.cerrada = false;
    }

    public void abrir() {
        System.out.println("Puerta7: ejecutando abrir()");
    }

    public void cerrar() {
        System.out.println("Puerta7: ejecutando cerrar()");
    }

    public void bloquear() {
        System.out.println("Puerta7: ejecutando bloquear()");
    }

}