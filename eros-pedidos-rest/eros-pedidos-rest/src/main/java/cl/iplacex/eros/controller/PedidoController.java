package cl.iplacex.eros.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import cl.iplacex.eros.model.Pedido;
import cl.iplacex.eros.model.RespuestaPedido;
import cl.iplacex.eros.service.PedidoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RespuestaPedido registrarPedido(@Valid @RequestBody Pedido pedido) {
        return pedidoService.registrarPedido(pedido);
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    @GetMapping("/{id}")
    public Pedido obtenerPedidoPorId(@PathVariable Integer id) {
        return pedidoService.obtenerPedidoPorId(id);
    }

    @PutMapping("/{id}/estado")
    public RespuestaPedido actualizarEstado(@PathVariable Integer id,
                                            @RequestBody Map<String, String> body) {
        String nuevoEstado = body.get("estado");
        return pedidoService.actualizarEstado(id, nuevoEstado);
    }

    @PutMapping("/{id}/abono")
    public RespuestaPedido registrarAbono(@PathVariable Integer id) {
        return pedidoService.registrarAbono(id);
    }

    @PutMapping("/{id}/pago-final")
    public RespuestaPedido registrarPagoFinal(@PathVariable Integer id) {
        return pedidoService.registrarPagoFinal(id);
    }

    @PutMapping("/{id}/entrega")
    public RespuestaPedido marcarEntregado(@PathVariable Integer id) {
        return pedidoService.marcarEntregado(id);
    }

    @PutMapping("/{id}/cerrar")
    public RespuestaPedido cerrarPedido(@PathVariable Integer id) {
        return pedidoService.cerrarPedido(id);
    }
}