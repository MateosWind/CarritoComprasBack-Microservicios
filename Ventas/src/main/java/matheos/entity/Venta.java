package matheos.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
public class Venta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;
    
    @Column(name = "carrito_id", nullable = false)
    private Long carritoId;
    
    public Venta() {
    }
    
    public Venta(Long carritoId) {
        this.carritoId = carritoId;
        this.fecha = LocalDateTime.now();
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
}
