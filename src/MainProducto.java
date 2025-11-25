public class MainProducto {
    public static void main(String[] args) {

        // Creo un producto electrónico
        Electronico movil = new Electronico("Samsung S24", 899.99, 10, 24);

        // Creo un producto alimenticio
        Alimento leche = new Alimento("Leche Entera", 1.20, 50, "10/12/2025");

        // Se muestra la información
        movil.mostrarInfo();
        leche.mostrarInfo();
    }
}
