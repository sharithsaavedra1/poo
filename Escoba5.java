public class Escoba5 {
    private String tipo;
    private String color;
    private String material;

    public Escoba5() {
        // valores por defecto
        this.tipo = "desconocido";
        this.color = "desconocido";
        this.material = "desconocido";
    }

    public void barrer() {
        System.out.println("Escoba5: ejecutando barrer()");
    }

    public void limpiar() {
        System.out.println("Escoba5: ejecutando limpiar()");
    }

    public void guardar() {
        System.out.println("Escoba5: ejecutando guardar()");
    }

}