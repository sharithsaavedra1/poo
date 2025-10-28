public class Suelo29 {
    private String material;
    private String color;
    private String limpio;

    public Suelo29() {
        // valores por defecto
        this.material = "desconocido";
        this.color = "desconocido";
        this.limpio = "desconocido";
    }

    public void limpiar() {
        System.out.println("Suelo29: ejecutando limpiar()");
    }

    public void ensuciar() {
        System.out.println("Suelo29: ejecutando ensuciar()");
    }

    public void secar() {
        System.out.println("Suelo29: ejecutando secar()");
    }

}