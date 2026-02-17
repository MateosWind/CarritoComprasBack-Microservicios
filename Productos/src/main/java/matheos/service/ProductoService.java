package matheos.service;

import matheos.Entity.Producto;
import matheos.dto.ProductoDTO;
import matheos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    public List<ProductoDTO> getAllProductos() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Optional<ProductoDTO> getProductoByCodigo(String codigo) {
        return productoRepository.findById(codigo)
                .map(this::convertToDTO);
    }
    public ProductoDTO createProducto(ProductoDTO productoDTO) {
        Producto producto = convertToEntity(productoDTO);
        Producto savedProducto = productoRepository.save(producto);
        return convertToDTO(savedProducto);
    }
    
    public Optional<ProductoDTO> updateProducto(String codigo, ProductoDTO productoDTO) {
        Optional<Producto> productoOptional = productoRepository.findById(codigo);
        
        if (productoOptional.isPresent()) {
            Producto producto = productoOptional.get();
            producto.setNombre(productoDTO.getNombre());
            producto.setMarca(productoDTO.getMarca());
            producto.setPrecioIndividual(productoDTO.getPrecioIndividual());
            
            Producto updatedProducto = productoRepository.save(producto);
            return Optional.of(convertToDTO(updatedProducto));
        }
        
        return Optional.empty();
    }
    
    public boolean deleteProducto(String codigo) {
        if (productoRepository.existsById(codigo)) {
            productoRepository.deleteById(codigo);
            return true;
        }
        return false;
    }
    
    private ProductoDTO convertToDTO(Producto producto) {
        return new ProductoDTO(
                producto.getCodigo(),
                producto.getNombre(),
                producto.getMarca(),
                producto.getPrecioIndividual()
        );
    }
    
    private Producto convertToEntity(ProductoDTO productoDTO) {
        Producto producto = new Producto();
        producto.setCodigo(productoDTO.getCodigo());
        producto.setNombre(productoDTO.getNombre());
        producto.setMarca(productoDTO.getMarca());
        producto.setPrecioIndividual(productoDTO.getPrecioIndividual());
        return producto;
    }
}
