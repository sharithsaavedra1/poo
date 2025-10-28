public class Recogedor4 {
    private String color;
    private String material;
    private int tamano;

    public Recogedor4() {
        // valores por defecto
        this.color = "desconocido";
        this.material = "desconocido";
        this.tamano = 0;
    }

    public void recogerBasura() {
        System.out.println("Recogedor4: ejecutando recogerBasura()");
    }

    public void vaciar() {
        System.out.println("Recogedor4: ejecutando vaciar()");
    }

    public void limpiar() {
        System.out.println("Recogedor4: ejecutando limpiar()");
    }

}