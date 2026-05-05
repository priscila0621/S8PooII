package ni.edu.uam.ejemplo_api.models;

public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private double descuento; // porcentaje (ej: 10 = 10%)

    // Constructor vacío
    public Producto() {
    }

    // Constructor con parámetros
    public Producto(int id, String nombre, double precio, int stock, double descuento) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descuento = descuento;
    }

    // Método para calcular precio con descuento
    public double getPrecioConDescuento() {
        return precio - (precio * (descuento / 100));
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }
}
