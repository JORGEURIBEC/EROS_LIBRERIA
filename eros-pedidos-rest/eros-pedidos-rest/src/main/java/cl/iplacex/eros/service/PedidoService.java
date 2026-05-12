package cl.iplacex.eros.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import cl.iplacex.eros.model.Pedido;
import cl.iplacex.eros.model.RespuestaPedido;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new ArrayList<>();
    private final AtomicInteger contador = new AtomicInteger(1);

    public RespuestaPedido registrarPedido(Pedido pedido) {
        int nuevoId = contador.getAndIncrement();
        pedido.setId(nuevoId);
        pedido.setEstado("PEDIDO_RECIBIDO");
        pedido.setAbonoRegistrado(false);
        pedido.setPagoFinalRegistrado(false);
        pedidos.add(pedido);

        return new RespuestaPedido(
                pedido.getId(),
                "Pedido registrado correctamente",
                pedido.getEstado()
        );
    }

    public List<Pedido> listarPedidos() {
        return pedidos;
    }

    public Pedido obtenerPedidoPorId(Integer id) {
        for (Pedido pedido : pedidos) {
            if (pedido.getId().equals(id)) {
                return pedido;
            }
        }
        return null;
    }

    public RespuestaPedido actualizarEstado(Integer id, String nuevoEstado) {
        Pedido pedido = obtenerPedidoPorId(id);

        if (pedido == null) {
            return new RespuestaPedido(id, "Pedido no encontrado", "ERROR");
        }

        pedido.setEstado(nuevoEstado);

        return new RespuestaPedido(
                pedido.getId(),
                "Estado actualizado correctamente",
                pedido.getEstado()
        );
    }

    public RespuestaPedido registrarAbono(Integer id) {
        Pedido pedido = obtenerPedidoPorId(id);

        if (pedido == null) {
            return new RespuestaPedido(id, "Pedido no encontrado", "ERROR");
        }

        pedido.setAbonoRegistrado(true);
        pedido.setEstado("ABONO_REGISTRADO");

        return new RespuestaPedido(
                pedido.getId(),
                "Abono registrado correctamente",
                pedido.getEstado()
        );
    }

    public RespuestaPedido registrarPagoFinal(Integer id) {
        Pedido pedido = obtenerPedidoPorId(id);

        if (pedido == null) {
            return new RespuestaPedido(id, "Pedido no encontrado", "ERROR");
        }

        pedido.setPagoFinalRegistrado(true);
        pedido.setEstado("PAGO_FINAL_REGISTRADO");

        return new RespuestaPedido(
                pedido.getId(),
                "Pago final registrado correctamente",
                pedido.getEstado()
        );
    }

    public RespuestaPedido marcarEntregado(Integer id) {
        Pedido pedido = obtenerPedidoPorId(id);

        if (pedido == null) {
            return new RespuestaPedido(id, "Pedido no encontrado", "ERROR");
        }

        pedido.setEstado("ENTREGADO");

        return new RespuestaPedido(
                pedido.getId(),
                "Pedido entregado correctamente",
                pedido.getEstado()
        );
    }

    public RespuestaPedido cerrarPedido(Integer id) {
        Pedido pedido = obtenerPedidoPorId(id);

        if (pedido == null) {
            return new RespuestaPedido(id, "Pedido no encontrado", "ERROR");
        }

        pedido.setEstado("CERRADO");

        return new RespuestaPedido(
                pedido.getId(),
                "Pedido cerrado correctamente",
                pedido.getEstado()
        );
    }
}