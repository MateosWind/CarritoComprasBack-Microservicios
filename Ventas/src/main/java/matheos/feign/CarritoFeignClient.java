package matheos.feign;

import matheos.dto.CarritoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Carrito-C", fallback = CarritoFeignClientFallback.class)
public interface CarritoFeignClient {
    
    @GetMapping("/api/carritos/{id}")
    CarritoDTO getCarritoById(@PathVariable Long id);
}
