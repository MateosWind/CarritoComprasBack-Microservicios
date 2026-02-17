package matheos.service;

import jakarta.persistence.EntityNotFoundException;
import matheos.dto.CarritoDTO;
import matheos.dto.ItemCarritoDTO;
import matheos.dto.ProductoDTO;
import matheos.entity.Carrito;
import matheos.entity.ItemCarrito;
import matheos.repository.CarritoRepository;
import matheos.repository.ItemCarritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CarritoService {
    
    @Autowired
    private CarritoRepository carritoRepository;
    
    @Autowired
    private ItemCarritoRepository itemCarritoRepository;
    
    @Autowired
    private ProductoServiceResilience productoServiceResilience;
    
    public CarritoDTO createCarrito() {
        Carrito carrito = new Carrito();
        Carrito savedCarrito = carritoRepository.save(carrito);
        return convertToDTO(savedCarrito);
    }
    
    public Optional<CarritoDTO> getCarritoById(Long id) {
        return carritoRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Transactional
    public Optional<CarritoDTO> agregarProducto(Long carritoId, String codigoProducto, Integer cantidad) {
        Carrito carrito = carritoRepository.findById(carritoId)
                .orElseThrow(() -> new EntityNotFoundException("Carrito no encontrado"));

        // 1. Buscar el item dentro de la colección del carrito
        Optional<ItemCarrito> itemExistente = carrito.getItems().stream()
                .filter(item -> item.getCodigoProducto().equals(codigoProducto))
                .findFirst();

        if (itemExistente.isPresent()) {
            // 2. Si existe, actualizamos el objeto que ya está en la memoria de JPA
            ItemCarrito item = itemExistente.get();
            item.setCantidad(item.getCantidad() + cantidad);
        } else {
            // 3. Si no existe, consultamos el precio y creamos
            ProductoDTO prod = productoServiceResilience.getProductoByCodigo(codigoProducto);
            ItemCarrito nuevoItem = new ItemCarrito(carrito, codigoProducto, cantidad, prod.getPrecioIndividual());
            carrito.getItems().add(nuevoItem);
        }

        // 4. Calcular y Guardar (JPA detecta los cambios automáticamente por el @Transactional)
        calcularPrecioTotal(carrito);
        return Optional.of(convertToDTO(carritoRepository.save(carrito)));
    }

    @Transactional
    public Optional<CarritoDTO> quitarProducto(Long carritoId, String codigoProducto, Integer cantidadAQuitar) {
        Carrito carrito = carritoRepository.findById(carritoId)
                .orElseThrow(() -> new EntityNotFoundException("Carrito no encontrado"));

        // Buscamos el ítem dentro de la lista del carrito para evitar el NonUniqueResult
        ItemCarrito item = carrito.getItems().stream()
                .filter(i -> i.getCodigoProducto().equals(codigoProducto))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("El producto no está en el carrito"));

        if (item.getCantidad() <= cantidadAQuitar) {
            // Si quitamos todo o más de lo que hay, eliminamos la fila
            carrito.getItems().remove(item);
            itemCarritoRepository.delete(item);
        } else {
            // Si solo quitamos una parte, restamos
            item.setCantidad(item.getCantidad() - cantidadAQuitar);
        }

        calcularPrecioTotal(carrito);
        return Optional.of(convertToDTO(carritoRepository.save(carrito)));
    }
    
    @Transactional
    public boolean eliminarItemCompleto(Long carritoId, String codigoProducto) {
        Optional<Carrito> carritoOptional = carritoRepository.findById(carritoId);
        if (carritoOptional.isEmpty()) {
            return false;
        }
        
        Optional<ItemCarrito> itemOptional = itemCarritoRepository
                .findByCarritoIdAndCodigoProducto(carritoId, codigoProducto);
        
        if (itemOptional.isEmpty()) {
            return false;
        }
        
        Carrito carrito = carritoOptional.get();
        ItemCarrito item = itemOptional.get();
        
        carrito.getItems().remove(item);
        itemCarritoRepository.delete(item);
        
        // Recalcular precio total
        calcularPrecioTotal(carrito);
        carritoRepository.save(carrito);
        
        return true;
    }
    
    private void calcularPrecioTotal(Carrito carrito) {
        double total = carrito.getItems().stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();
        carrito.setPrecioTotal(total);
    }
    
    private CarritoDTO convertToDTO(Carrito carrito) {
        CarritoDTO dto = new CarritoDTO();
        dto.setId(carrito.getId());
        dto.setPrecioTotal(carrito.getPrecioTotal());
        
        // Convertir items y obtener información del producto
        List<ItemCarritoDTO> itemsDTO = carrito.getItems().stream()
                .map(this::convertItemToDTO)
                .collect(Collectors.toList());
        dto.setItems(itemsDTO);
        
        return dto;
    }
    
    private ItemCarritoDTO convertItemToDTO(ItemCarrito item) {
        ItemCarritoDTO dto = new ItemCarritoDTO();
        dto.setId(item.getId());
        dto.setCodigoProducto(item.getCodigoProducto());
        dto.setCantidad(item.getCantidad());
        dto.setPrecioUnitario(item.getPrecioUnitario());
        dto.setSubtotal(item.getSubtotal());
        
        // Obtener información del producto
        ProductoDTO producto = productoServiceResilience.getProductoByCodigo(item.getCodigoProducto());
        if (producto != null) {
            dto.setNombreProducto(producto.getNombre());
            dto.setMarcaProducto(producto.getMarca());
        }
        
        return dto;
    }
}
