package matheos.dto;

import java.time.LocalDateTime;
import java.util.List;

public class VentaDTO {
    private Long id;
    private LocalDateTime fecha;
    private Long carritoId;
    private Double montoTotal;
    private List<ItemCarritoDTO> productos;
    
    public VentaDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDateTime getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    
    public Long getCarritoId() {
        return carritoId;
    }
    
    public void setCarritoId(Long carritoId) {
        this.carritoId = carritoId;
    }
    
    public Double getMontoTotal() {
        return montoTotal;
    }
    
    public void setMontoTotal(Double montoTotal) {
        this.montoTotal = montoTotal;
    }
    
    public List<ItemCarritoDTO> getProductos() {
        return productos;
    }
    
    public void setProductos(List<ItemCarritoDTO> productos) {
        this.productos = productos;
    }
}
