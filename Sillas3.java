public class Sillas3 {
    private String color;
    private String material;
    private String tieneRespaldo;

    public Sillas3() {
        // valores por defecto
        this.color = "desconocido";
        this.material = "desconocido";
        this.tieneRespaldo = "desconocido";
    }

    public void sentarse() {
        System.out.println("Sillas3: ejecutando sentarse()");
    }

    public void mover() {
        System.out.println("Sillas3: ejecutando mover()");
    }

    public void limpiar() {
        System.out.println("Sillas3: ejecutando limpiar()");
    }

}