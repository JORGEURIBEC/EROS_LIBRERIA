package cl.iplacex.eros.model;

import jakarta.validation.constraints.NotBlank;

public class Pedido {

    private Integer id;

    @NotBlank(message = "El cliente es obligatorio")
    private String cliente;

    @NotBlank(message = "El canal es obligatorio")
    private String canal;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @NotBlank(message = "La prioridad es obligatoria")
    private String prioridad;

    @NotBlank(message = "La fecha de entrega es obligatoria")
    private String fechaEntrega;

    private String estado;
    private boolean abonoRegistrado;
    private boolean pagoFinalRegistrado;

    public Pedido() {
    }

    public Pedido(Integer id, String cliente, String canal, String descripcion,
                  String prioridad, String fechaEntrega, String estado,
                  boolean abonoRegistrado, boolean pagoFinalRegistrado) {
        this.id = id;
        this.cliente = cliente;
        this.canal = canal;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.abonoRegistrado = abonoRegistrado;
        this.pagoFinalRegistrado = pagoFinalRegistrado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isAbonoRegistrado() {
        return abonoRegistrado;
    }

    public void setAbonoRegistrado(boolean abonoRegistrado) {
        this.abonoRegistrado = abonoRegistrado;
    }

    public boolean isPagoFinalRegistrado() {
        return pagoFinalRegistrado;
    }

    public void setPagoFinalRegistrado(boolean pagoFinalRegistrado) {
        this.pagoFinalRegistrado = pagoFinalRegistrado;
    }
}