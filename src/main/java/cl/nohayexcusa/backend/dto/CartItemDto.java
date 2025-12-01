package cl.nohayexcusa.backend.dto;

public class CartItemDto {
    private Long productoId;
    private Integer cantidad;

    public CartItemDto() {}

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}