package cl.iplacex.eros.model;

public class RespuestaPedido {

    private Integer id;
    private String mensaje;
    private String estado;

    public RespuestaPedido() {
    }

    public RespuestaPedido(Integer id, String mensaje, String estado) {
        this.id = id;
        this.mensaje = mensaje;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}