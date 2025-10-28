public class Mesa1 {
    private String color;
    private int tamano;
    private String material;

    public Mesa1() {
        // valores por defecto
        this.color = "desconocido";
        this.tamano = 0;
        this.material = "desconocido";
    }

    public void ponerObjeto() {
        System.out.println("Mesa1: ejecutando ponerObjeto()");
    }

    public void comer() {
        System.out.println("Mesa1: ejecutando comer()");
    }

    public void limpiar() {
        System.out.println("Mesa1: ejecutando limpiar()");
    }

}