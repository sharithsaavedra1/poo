public class Locker15 {
    private int numero;
    private String color;
    private boolean cerrado;

    public Locker15() {
        // valores por defecto
        this.numero = 0;
        this.color = "desconocido";
        this.cerrado = false;
    }

    public void abrir() {
        System.out.println("Locker15: ejecutando abrir()");
    }

    public void cerrar() {
        System.out.println("Locker15: ejecutando cerrar()");
    }

    public void guardarObjetos() {
        System.out.println("Locker15: ejecutando guardarObjetos()");
    }

}