package matheos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CarritoCApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarritoCApplication.class, args);
	}

}
