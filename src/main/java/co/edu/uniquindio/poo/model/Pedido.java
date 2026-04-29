package co.edu.uniquindio.poo.model;

import java.util.HashMap;
import java.util.Map;

public class Pedido {
    private int id;
    private Map<Producto, Integer> productos;
    private EstadoPedido estado;

    public Pedido(int id, Map<Producto, Integer> productos) {
        this.id = id;
        this.productos = productos;
        this.estado = EstadoPedido.REGISTRADO;
    }

    public int getId() {
        return id;
    }

    public Map<Producto, Integer> getProductos() {
        return productos;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public double calcularTotal() {
        double total = 0.0;

        for (Map.Entry<Producto, Integer> entry : productos.entrySet()) {
            Producto producto = entry.getKey();
            Integer cantidad = entry.getValue();

            total += producto.getPrecio() * cantidad;
        }

        return total;

    }

    @Override
    public String toString() {
        return "Pedido #" + id +
                " | Estado: " + estado +
                " | Total: $" + calcularTotal();
    }

    //===============PARA INTERFAZ=============
    public Map<String, Object> toDTO() {
        Map<String, Object> dto = new HashMap<>();

        dto.put("id", id);
        dto.put("estado", estado.toString());
        dto.put("total", calcularTotal());

        return dto;
    }

}
