package matheos.service;

import matheos.dto.CarritoDTO;
import matheos.dto.VentaDTO;
import matheos.entity.Venta;
import matheos.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class VentaService {
    
    @Autowired
    private VentaRepository ventaRepository;
    
    @Autowired
    private CarritoServiceResilience carritoServiceResilience;
    
    @Transactional
    public VentaDTO createVenta(Long carritoId) {
        // Verificar que el carrito existe
        CarritoDTO carritoDTO = carritoServiceResilience.getCarritoById(carritoId);
        if (carritoDTO == null) {
            throw new RuntimeException("El carrito con ID " + carritoId + " no existe o el servicio no está disponible");
        }
        
        // Crear la venta
        Venta venta = new Venta(carritoId);
        Venta savedVenta = ventaRepository.save(venta);
        
        // Convertir a DTO con información del carrito
        return convertToDTO(savedVenta, carritoDTO);
    }
    
    public Optional<VentaDTO> getVentaById(Long id) {
        return ventaRepository.findById(id)
                .map(venta -> {
                    // Obtener información del carrito
                    CarritoDTO carritoDTO = carritoServiceResilience.getCarritoById(venta.getCarritoId());
                    return convertToDTO(venta, carritoDTO);
                });
    }
    
    public List<VentaDTO> getAllVentas() {
        return ventaRepository.findAll()
                .stream()
                .map(venta -> {
                    CarritoDTO carritoDTO = carritoServiceResilience.getCarritoById(venta.getCarritoId());
                    return convertToDTO(venta, carritoDTO);
                })
                .collect(Collectors.toList());
    }
    
    private VentaDTO convertToDTO(Venta venta, CarritoDTO carritoDTO) {
        VentaDTO dto = new VentaDTO();
        dto.setId(venta.getId());
        dto.setFecha(venta.getFecha());
        dto.setCarritoId(venta.getCarritoId());
        
        if (carritoDTO != null) {
            dto.setMontoTotal(carritoDTO.getPrecioTotal());
            dto.setProductos(carritoDTO.getItems());
        }
        
        return dto;
    }
}
