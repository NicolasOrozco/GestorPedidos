package co.edu.uniquindio.poo.app;

import io.javalin.Javalin;
import co.edu.uniquindio.poo.service.PedidoService;
import co.edu.uniquindio.poo.model.Producto;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        PedidoService service = new PedidoService();

        var app = Javalin.create(config -> {
            config.bundledPlugins.enableCors(cors -> {
                cors.addRule(it -> it.anyHost()); // Permite que el HTML se conecte
            });
        }).start(8080);

        app.get("/pedidos", ctx -> {
            ctx.json(service.obtenerPedidosDTO());
        });

        app.post("/pedidos", ctx -> {
            List<Map<String, Object>> items = ctx.bodyAsClass(List.class);
            Map<Producto, Integer> productosParaPedido = new HashMap<>();

            Map<String, Producto> catalogo = Map.of(
                    "1", new Producto("Computador", "1", 2500000),
                    "2", new Producto("Mouse", "2", 50000),
                    "3", new Producto("Teclado", "3", 120000)
            );

            for (Map<String, Object> item : items) {
                String idProd = item.get("id").toString();
                int cant = ((Number) item.get("cantidad")).intValue();

                if (catalogo.containsKey(idProd)) {
                    productosParaPedido.put(catalogo.get(idProd), cant);
                }
            }

            service.registrarPedido(productosParaPedido);
            ctx.status(201).json(Map.of("status", "ok"));
        });

        app.put("/pedidos/despachar/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (service.despacharPedido(id)) {
                ctx.result("Despachado");
            } else {
                ctx.status(404).result("No encontrado o ya despachado");
            }
        });
    }
}
