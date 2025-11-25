public class Producto {

    protected String nombre;
    protected double precio;
    protected int cantidad;

    // Constructor que inicializa los atributos comunes
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Metodo que muestra la información del producto
    public void mostrarInfo() {
        System.out.println ("Producto: " + nombre + " Precio: " + precio + " Cantidad: " + cantidad);
    }
}
