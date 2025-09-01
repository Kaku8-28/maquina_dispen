public class persona {
    private String nombre;
    private double dinero;

    public persona(String nombre, double dinero) {
        this.nombre = nombre;
        this.dinero =dinero;
    }
        public String getNombre() {
            return nombre;

        }
public void setNombre() {
this.nombre = nombre;
}
public double getDinero() {
    return dinero;
}
public void setDinero(double dinero) {
    this.dinero = dinero;
}
public void recibirproducto(producto producto) {
    System.out.println("la persona " + this.nombre + "ha recibido el producto ");
}
public void recibirCambio(double cambio) {
    this.dinero += cambio;
    System.out.println("la persona " + this.nombre + "ha recibido un cambio de: " + cambio);
}
    }

