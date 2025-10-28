public class Camisas23 {
    private String color;
    private String talla;
    private String material;

    public Camisas23() {
        // valores por defecto
        this.color = "desconocido";
        this.talla = "desconocido";
        this.material = "desconocido";
    }

    public void vestir() {
        System.out.println("Camisas23: ejecutando vestir()");
    }

    public void planchar() {
        System.out.println("Camisas23: ejecutando planchar()");
    }

    public void lavar() {
        System.out.println("Camisas23: ejecutando lavar()");
    }

}