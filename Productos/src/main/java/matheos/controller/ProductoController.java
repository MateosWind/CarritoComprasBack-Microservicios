package matheos.controller;

import matheos.dto.ProductoDTO;
import matheos.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    
    @Autowired
    private ProductoService productoService;
    
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getAllProductos() {
        List<ProductoDTO> productos = productoService.getAllProductos();
        return ResponseEntity.ok(productos);
    }
    
    @GetMapping("/{codigo}")
    public ResponseEntity<ProductoDTO> getProductoByCodigo(@PathVariable String codigo) {
        Optional<ProductoDTO> producto = productoService.getProductoByCodigo(codigo);
        return producto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<ProductoDTO> createProducto(@RequestBody ProductoDTO productoDTO) {
        ProductoDTO createdProducto = productoService.createProducto(productoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProducto);
    }
    
    @PutMapping("/{codigo}")
    public ResponseEntity<ProductoDTO> updateProducto(@PathVariable String codigo, @RequestBody ProductoDTO productoDTO) {
        Optional<ProductoDTO> updatedProducto = productoService.updateProducto(codigo, productoDTO);
        return updatedProducto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deleteProducto(@PathVariable String codigo) {
        boolean deleted = productoService.deleteProducto(codigo);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
