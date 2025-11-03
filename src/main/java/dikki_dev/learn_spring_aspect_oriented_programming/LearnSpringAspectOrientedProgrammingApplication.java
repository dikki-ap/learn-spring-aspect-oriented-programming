package dikki_dev.learn_spring_aspect_oriented_programming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy // Mengaktifkan Spring AOP
@SpringBootApplication
public class LearnSpringAspectOrientedProgrammingApplication {

	public static void main(String[] args) {
		SpringApplication.run(LearnSpringAspectOrientedProgrammingApplication.class, args);
	}

}
