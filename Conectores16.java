public class Conectores16 {
    private String tipo;
    private String color;
    private boolean funcional;

    public Conectores16() {
        // valores por defecto
        this.tipo = "desconocido";
        this.color = "desconocido";
        this.funcional = false;
    }

    public void conectar() {
        System.out.println("Conectores16: ejecutando conectar()");
    }

    public void desconectar() {
        System.out.println("Conectores16: ejecutando desconectar()");
    }

    public void revisar() {
        System.out.println("Conectores16: ejecutando revisar()");
    }

}