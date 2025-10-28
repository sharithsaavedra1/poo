public class Cuadernos26 {
    private String marca;
    private int hojas;
    private String color;

    public Cuadernos26() {
        // valores por defecto
        this.marca = "desconocido";
        this.hojas = 0;
        this.color = "desconocido";
    }

    public void escribir() {
        System.out.println("Cuadernos26: ejecutando escribir()");
    }

    public void arrancarHoja() {
        System.out.println("Cuadernos26: ejecutando arrancarHoja()");
    }

    public void guardar() {
        System.out.println("Cuadernos26: ejecutando guardar()");
    }

}