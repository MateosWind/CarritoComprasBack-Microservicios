package matheos.feign;

import matheos.dto.CarritoDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CarritoFeignClientFallback implements CarritoFeignClient {
    
    private static final Logger logger = LoggerFactory.getLogger(CarritoFeignClientFallback.class);
    
    @Override
    public CarritoDTO getCarritoById(Long id) {
        logger.warn("Fallback method ejecutado para obtener carrito con ID: {}", id);
        logger.warn("El servicio de Carrito-C no está disponible. Retornando null.");
        return null;
    }
}
