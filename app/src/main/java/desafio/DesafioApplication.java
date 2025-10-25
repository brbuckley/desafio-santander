package desafio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/** Springboot main class. */
@SpringBootApplication
@EnableJpaRepositories
@EnableCaching
public class DesafioApplication {

  /**
   * Springboot main method.
   *
   * @param args CLI arguments.
   */
  public static void main(String[] args) {
    SpringApplication.run(DesafioApplication.class, args);
  }
}
