public class Alimento extends Producto {

    private String fechaCaducidad;   // el formato es: "dd/mm/yyyy"

    // Constructor de alimento uso super() y se añade fecha de caducidad
    public Alimento(String nombre, double precio, int cantidad, String fechaCaducidad) {
        super(nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Alimento: " + nombre + " Precio: " + precio + " Cantidad: " + cantidad +
                " Fecha de caducidad: " + fechaCaducidad);
    }
}
