public class Zapatos21 {
    private String color;
    private String talla;
    private String material;

    public Zapatos21() {
        // valores por defecto
        this.color = "desconocido";
        this.talla = "desconocido";
        this.material = "desconocido";
    }

    public void calzar() {
        System.out.println("Zapatos21: ejecutando calzar()");
    }

    public void limpiar() {
        System.out.println("Zapatos21: ejecutando limpiar()");
    }

    public void guardar() {
        System.out.println("Zapatos21: ejecutando guardar()");
    }

}