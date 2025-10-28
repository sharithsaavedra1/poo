public class Tablero2 {
    private String color;
    private String material;
    private String tipo;

    public Tablero2() {
        // valores por defecto
        this.color = "desconocido";
        this.material = "desconocido";
        this.tipo = "desconocido";
    }

    public void escribir() {
        System.out.println("Tablero2: ejecutando escribir()");
    }

    public void borrar() {
        System.out.println("Tablero2: ejecutando borrar()");
    }

    public void limpiar() {
        System.out.println("Tablero2: ejecutando limpiar()");
    }

}