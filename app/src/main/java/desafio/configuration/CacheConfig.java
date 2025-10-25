package desafio.configuration;

import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.concurrent.TimeUnit;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Spring configuration for Caffeine cache used in the application. */
@Configuration
public class CacheConfig {

  /**
   * Configures the Caffeine cache builder with expiration, maximum size, and statistics.
   *
   * @return cache builder.
   */
  @Bean
  public Caffeine<Object, Object> caffeineConfig() {
    return Caffeine.newBuilder()
        .expireAfterWrite(5, TimeUnit.MINUTES)
        .maximumSize(10)
        .recordStats();
  }

  /**
   * Creates a {@link CacheManager} using Caffeine with the "agencias" cache.
   *
   * @param caffeine the {@link Caffeine} cache configuration bean.
   * @return a configured {@link CacheManager}.
   */
  @Bean
  public CacheManager cacheManager(Caffeine<Object, Object> caffeine) {
    CaffeineCacheManager cacheManager = new CaffeineCacheManager("agencias");
    cacheManager.setCaffeine(caffeine);
    return cacheManager;
  }
}
