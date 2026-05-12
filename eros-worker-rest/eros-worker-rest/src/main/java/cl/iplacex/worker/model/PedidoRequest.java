package cl.iplacex.worker.model;

public class PedidoRequest {

    private String cliente;
    private String canal;
    private String descripcion;
    private String prioridad;
    private String fechaEntrega;

    public PedidoRequest() {
    }

    public PedidoRequest(String cliente, String canal, String descripcion, String prioridad, String fechaEntrega) {
        this.cliente = cliente;
        this.canal = canal;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaEntrega = fechaEntrega;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
}