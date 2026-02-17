package matheos.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import matheos.dto.ProductoDTO;
import matheos.feign.ProductoFeignClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoServiceResilience {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductoServiceResilience.class);
    
    @Autowired
    private ProductoFeignClient productoFeignClient;
    
    @CircuitBreaker(name = "productoService", fallbackMethod = "getProductoFallback")
    @Retry(name = "productoService")
    public ProductoDTO getProductoByCodigo(String codigo) {
        logger.info("Intentando obtener producto con código: {}", codigo);
        return productoFeignClient.getProductoByCodigo(codigo);
    }
    
    private ProductoDTO getProductoFallback(String codigo, Exception e) {
        logger.error("Error al obtener producto con código: {}. Ejecutando fallback. Error: {}", codigo, e.getMessage());
        return null;
    }
}
