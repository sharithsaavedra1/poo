public class CablesVideo12 {
    private String tipo;
    private int longitud;
    private String color;

    public CablesVideo12() {
        // valores por defecto
        this.tipo = "desconocido";
        this.longitud = 0;
        this.color = "desconocido";
    }

    public void conectar() {
        System.out.println("CablesVideo12: ejecutando conectar()");
    }

    public void desconectar() {
        System.out.println("CablesVideo12: ejecutando desconectar()");
    }

    public void enrollar() {
        System.out.println("CablesVideo12: ejecutando enrollar()");
    }

}