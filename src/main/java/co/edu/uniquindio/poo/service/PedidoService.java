package co.edu.uniquindio.poo.service;

import co.edu.uniquindio.poo.model.*;
import com.google.gson.Gson;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PedidoService {

    private Map<Integer, Pedido> pedidos;
    private int contadorId;

    public PedidoService() {
        pedidos = new HashMap<>();
        contadorId = 1;
    }

    public Pedido registrarPedido(Map<Producto, Integer> productos) {
        Pedido pedido = new Pedido(contadorId++, productos);
        pedidos.put(pedido.getId(), pedido);
        return pedido;
    }

    public String verTodosLosPedidos() {
        StringBuilder sb = new StringBuilder();

        for (Pedido p : pedidos.values()) {
            sb.append(p.toString()).append("\n");
        }

        return sb.toString();
    }

    public String consultarPedido(int id) {
        Pedido pedido = pedidos.get(id);

        if (pedido == null) {
            return "Pedido no encontrado";
        }

        return pedido.toString();
    }

    public boolean despacharPedido(int id) {
        Pedido pedido = pedidos.get(id);

        if (pedido != null && pedido.getEstado() == EstadoPedido.REGISTRADO) {
            pedido.setEstado(EstadoPedido.DESPACHADO);
            return true;
        }
        return false;
    }

    //==============PARA INTERFAZ==========

    public List<Map<String, Object>> obtenerPedidosDTO() {
        List<Map<String, Object>> lista = new ArrayList<>();

        for (Pedido p : pedidos.values()) {
            lista.add(p.toDTO());
        }

        return lista;
    }

    public void exportarPedidosJSON(String ruta) {
        Gson gson = new Gson();

        try (FileWriter writer = new FileWriter(ruta)) {
            gson.toJson(obtenerPedidosDTO(), writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}