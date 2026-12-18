package springAI.Tool.Calling.Spring.AI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class SpringAiToolCallingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiToolCallingApplication.class, args);
	}

	@Bean
	WebMvcConfigurer corsConfigure() {

		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(
					org.springframework.web.servlet.config.annotation.CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOrigins("*")
						.allowedMethods("GET", "POST", "PUT", "DELETE", " OPTIONS");
			}
		};
	}
}