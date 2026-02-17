package matheos.controller;

import matheos.dto.CarritoDTO;
import matheos.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/carritos")
public class CarritoController {
    
    @Autowired
    private CarritoService carritoService;
    
    @PostMapping
    public ResponseEntity<CarritoDTO> createCarrito() {
        CarritoDTO carrito = carritoService.createCarrito();
        return ResponseEntity.status(HttpStatus.CREATED).body(carrito);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CarritoDTO> getCarritoById(@PathVariable Long id) {
        Optional<CarritoDTO> carrito = carritoService.getCarritoById(id);
        return carrito.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{id}/agregar")
    public ResponseEntity<CarritoDTO> agregarProducto(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request) {
        
        String codigoProducto = (String) request.get("codigoProducto");
        Integer cantidad = ((Number) request.get("cantidad")).intValue();
        
        Optional<CarritoDTO> carrito = carritoService.agregarProducto(id, codigoProducto, cantidad);
        return carrito.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{id}/quitar")
    public ResponseEntity<CarritoDTO> quitarProducto(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request) {
        
        String codigoProducto = (String) request.get("codigoProducto");
        Integer cantidad = ((Number) request.get("cantidad")).intValue();
        
        Optional<CarritoDTO> carrito = carritoService.quitarProducto(id, codigoProducto, cantidad);
        return carrito.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}/items/{codigoProducto}")
    public ResponseEntity<Void> eliminarItem(
            @PathVariable Long id,
            @PathVariable String codigoProducto) {
        
        boolean deleted = carritoService.eliminarItemCompleto(id, codigoProducto);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
