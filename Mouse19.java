public class Mouse19 {
    private String marca;
    private String tipo;
    private boolean inalambrico;

    public Mouse19() {
        // valores por defecto
        this.marca = "desconocido";
        this.tipo = "desconocido";
        this.inalambrico = false;
    }

    public void mover() {
        System.out.println("Mouse19: ejecutando mover()");
    }

    public void hacerClick() {
        System.out.println("Mouse19: ejecutando hacerClick()");
    }

    public void conectar() {
        System.out.println("Mouse19: ejecutando conectar()");
    }

}