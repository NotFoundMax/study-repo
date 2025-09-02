/**
 * Clase que representa un producto dentro de la tienda.
 * Incluye atributos básicos como nombre, precio y stock.
 */
public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    /**
     * Constructor del producto.
     * @param nombre nombre del producto
     * @param precio precio unitario
     * @param stock cantidad en inventario
     */
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    /**
     * Calcula el precio total basado en la cantidad solicitada.
     * @param cantidad número de productos
     * @return precio total
     */
    public double calcularTotal(int cantidad) {
        return precio * cantidad;
    }
}
