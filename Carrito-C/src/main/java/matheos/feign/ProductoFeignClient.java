package matheos.feign;

import matheos.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Productos", fallback = ProductoFeignClientFallback.class)
public interface ProductoFeignClient {
    
    @GetMapping("/api/productos/{codigo}")
    ProductoDTO getProductoByCodigo(@PathVariable String codigo);
}
