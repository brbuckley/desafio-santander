package desafio.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import desafio.api.model.agencia.AgenciaRequest;
import desafio.api.model.agencia.AgenciaResponse;
import desafio.api.model.usuario.DistanciaResponse;
import desafio.api.model.usuario.UsuarioResponse;
import desafio.exception.NotExistException;
import desafio.mapper.AgenciaMapper;
import desafio.persistence.domain.AgenciaEntity;
import desafio.persistence.repository.AgenciaRepository;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/** Desafio services. */
@Service
@Slf4j
public class AgenciaService {

  private ObjectMapper mapper;
  private AgenciaRepository agenciaRepository;
  private AgenciaMapper agenciaMapper;
  private final CacheManager cacheManager;

  /**
   * Custom constructor. Initializes the repositories and mapper.
   *
   * @param agenciaRepository Agencia repository.
   * @param mapper Object mapper.
   * @param agenciaMapper Agencia mapper.
   */
  public AgenciaService(
      AgenciaRepository agenciaRepository,
      ObjectMapper mapper,
      AgenciaMapper agenciaMapper,
      CacheManager cacheManager) {
    this.agenciaRepository = agenciaRepository;
    this.mapper = mapper;
    this.agenciaMapper = agenciaMapper;
    this.cacheManager = cacheManager;
  }

  /**
   * Persists a new agencia to the DataBase.
   *
   * @param agencia Agencia Minimal Object.
   * @return Agencia created.
   * @throws JsonProcessingException Json Processing Exception.
   */
  @CacheEvict(value = "agencias", allEntries = true) // <-- flush cache
  public AgenciaResponse postAgencia(AgenciaRequest agencia) throws JsonProcessingException {
    log.info("POST request received for agencia: {}", mapper.writeValueAsString(agencia));
    AgenciaEntity agenciaEntity = new AgenciaEntity();
    agenciaMapper.toEntity(agenciaEntity, agencia);
    agenciaEntity = agenciaRepository.save(agenciaEntity);
    log.info("Added new Agencia: {} id: {}", agenciaEntity.getNome(), agenciaEntity.getId());
    return agenciaMapper.fromEntity(agenciaEntity);
  }

  /**
   * Caches only the DB findAll query, since it shouldn't change often.
   *
   * @return Cache.
   */
  @Cacheable("agencias")
  public List<AgenciaEntity> getAllAgencias() {
    log.info("Querying DB");
    return agenciaRepository.findAll();
  }

  /** Distancia formula = sqrt (x2​−x1​)^2+(y2​−y1​)^2. */
  private BigDecimal calculateDistancia(
      BigDecimal x1, BigDecimal y1, BigDecimal x2, BigDecimal y2) {
    BigDecimal dx = x1.subtract(x2);
    BigDecimal dy = y1.subtract(y2);
    dx = dx.multiply(dx);
    dy = dy.multiply(dy);
    return dx.add(dy).sqrt(new MathContext(10, RoundingMode.HALF_UP));
  }

  /**
   * Gets all agencias from the DataBase and calculate distancia from usuario.
   *
   * @param posX Usuario posX.
   * @param posY Usuario posY.
   * @param agencias Agencias cache.
   * @return Distancia.
   * @throws NotExistException Not Exist Exception.
   */
  public UsuarioResponse getDistancia(
      BigDecimal posX, BigDecimal posY, List<AgenciaEntity> agencias) throws NotExistException {
    if (agencias.isEmpty()) {
      log.info("Agencias Not Found");
      throw new NotExistException("Agencia");
    } else {
      log.info("Found Agencias");
      List<DistanciaResponse> distancias = new ArrayList<>();
      for (AgenciaEntity agencia : agencias) {
        BigDecimal distancia =
            this.calculateDistancia(posX, posY, agencia.getPosX(), agencia.getPosY());
        distancias.add(new DistanciaResponse(agencia.getNome(), distancia));
      }
      distancias.sort((d1, d2) -> d1.getDistancia().compareTo(d2.getDistancia()));
      return new UsuarioResponse(distancias);
    }
  }
}
