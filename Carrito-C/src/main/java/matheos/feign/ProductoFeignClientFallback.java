package matheos.feign;

import matheos.dto.ProductoDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ProductoFeignClientFallback implements ProductoFeignClient {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductoFeignClientFallback.class);
    
    @Override
    public ProductoDTO getProductoByCodigo(String codigo) {
        logger.warn("Fallback method ejecutado para obtener producto con código: {}", codigo);
        logger.warn("El servicio de Productos no está disponible. Retornando null.");
        return null;
    }
}
