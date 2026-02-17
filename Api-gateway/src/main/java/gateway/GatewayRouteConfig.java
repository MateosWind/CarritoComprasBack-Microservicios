package gateway;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouterFunction<ServerResponse> productosRoute() {
        return route("productos-service")
            .GET("/api/productos/**", http())
            .POST("/api/productos/**", http())
            .PUT("/api/productos/**", http())
            .DELETE("/api/productos/**", http())
            .before(uri("http://Productos"))
            .filter(lb("Productos"))
            .build();
    }

    @Bean
    public RouterFunction<ServerResponse> carritosRoute() {
        return route("carritos-service")
            .GET("/api/carritos/**", http())
            .POST("/api/carritos/**", http())
            .PUT("/api/carritos/**", http())
            .DELETE("/api/carritos/**", http())
            .before(uri("http://Carrito-C"))
            .filter(lb("Carrito-C"))
            .build();
    }

    @Bean
    public RouterFunction<ServerResponse> ventasRoute() {
        return route("ventas-service")
            .GET("/api/ventas/**", http())
            .POST("/api/ventas/**", http())
            .PUT("/api/ventas/**", http())
            .DELETE("/api/ventas/**", http())
            .before(uri("http://Ventas"))
            .filter(lb("Ventas"))
            .build();
    }
}
