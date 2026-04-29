package co.edu.uniquindio.poo.model;

public class Producto {
    private String nombre;
    private String id;
    private double precio;

    public Producto(String nombre, String id, double precio) {
        this.nombre = nombre;
        this.id = id;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Producto: " + nombre + "\nId: " + id + "\nPrecio: " + precio;
    }
}
