public class Electronico extends Producto {

    private int garantia;   // meses de garantía

    // Constructor de electrónico uso super() y se añade garantía
    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
        this.garantia = garantia;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Electrónico: " + nombre + " Precio: " + precio + " Cantidad: " + cantidad + " Garantía: "
                + garantia + " meses");
    }
}
