public class CablesPoder13 {
    private String tipo;
    private int longitud;
    private String estado;

    public CablesPoder13() {
        // valores por defecto
        this.tipo = "desconocido";
        this.longitud = 0;
        this.estado = "desconocido";
    }

    public void conectar() {
        System.out.println("CablesPoder13: ejecutando conectar()");
    }

    public void desconectar() {
        System.out.println("CablesPoder13: ejecutando desconectar()");
    }

    public void revisar() {
        System.out.println("CablesPoder13: ejecutando revisar()");
    }

}