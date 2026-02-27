package kr.zone.minus.spring_int;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringIntApplication {
	public static void main(String[] args) {
		SpringApplication.run(SpringIntApplication.class, args);
	}
}

