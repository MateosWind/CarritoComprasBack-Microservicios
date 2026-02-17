package matheos.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import matheos.dto.CarritoDTO;
import matheos.feign.CarritoFeignClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CarritoServiceResilience {
    
    private static final Logger logger = LoggerFactory.getLogger(CarritoServiceResilience.class);
    
    @Autowired
    private CarritoFeignClient carritoFeignClient;
    
    @CircuitBreaker(name = "carritoService", fallbackMethod = "getCarritoFallback")
    @Retry(name = "carritoService")
    public CarritoDTO getCarritoById(Long id) {
        logger.info("Intentando obtener carrito con ID: {}", id);
        return carritoFeignClient.getCarritoById(id);
    }
    
    private CarritoDTO getCarritoFallback(Long id, Exception e) {
        logger.error("Error al obtener carrito con ID: {}. Ejecutando fallback. Error: {}", id, e.getMessage());
        return null;
    }
}
