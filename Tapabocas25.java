public class Tapabocas25 {
    private String color;
    private String material;
    private boolean reutilizable;

    public Tapabocas25() {
        // valores por defecto
        this.color = "desconocido";
        this.material = "desconocido";
        this.reutilizable = false;
    }

    public void colocar() {
        System.out.println("Tapabocas25: ejecutando colocar()");
    }

    public void quitar() {
        System.out.println("Tapabocas25: ejecutando quitar()");
    }

    public void lavar() {
        System.out.println("Tapabocas25: ejecutando lavar()");
    }

}