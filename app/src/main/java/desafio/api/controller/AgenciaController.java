package desafio.api.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import desafio.api.model.agencia.AgenciaRequest;
import desafio.exception.NotExistException;
import desafio.persistence.domain.AgenciaEntity;
import desafio.service.AgenciaService;
import desafio.util.HeadersUtil;
import java.math.BigDecimal;
import java.util.List;
import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Controller for the agencia services. */
@RestController
@Validated
@Slf4j
public class AgenciaController {

  private AgenciaService agenciaService;

  /**
   * Custom constructor to inject the needed services.
   *
   * @param agenciaService Agencia service.
   */
  public AgenciaController(AgenciaService agenciaService) {
    this.agenciaService = agenciaService;
  }

  /**
   * Post endpoint to add a new agencia to the system.
   *
   * @param correlationId Optional correlation id header.
   * @param agencia Agencia information.
   * @return Agencia.
   * @throws NotExistException Not Exist Exception.
   * @throws JsonProcessingException Json Processing Exception.
   */
  @PostMapping(value = "/desafio/cadastrar", produces = "application/json")
  public ResponseEntity postAgencia(
      @RequestHeader(name = "X-Correlation-Id", required = false) String correlationId,
      @Valid @RequestBody AgenciaRequest agencia)
      throws NotExistException, JsonProcessingException {
    log.info("Cache flushed");
    return ResponseEntity.status(201)
        .headers(HeadersUtil.defaultHeaders(correlationId))
        .body(agenciaService.postAgencia(agencia));
  }

  /**
   * Get endpoint to calculate the distance between the user and the agencias.
   *
   * @param correlationId Optional correlation id header.
   * @param posX PosX.
   * @param posY PosY.
   * @return Distancia.
   * @throws NotExistException Not Exist Exception.
   */
  @GetMapping(value = "/desafio/distancia", produces = "application/json")
  public ResponseEntity getDistancia(
      @RequestHeader(name = "X-Correlation-Id", required = false) String correlationId,
      @RequestParam(name = "posX", required = true) BigDecimal posX,
      @RequestParam(name = "posY", required = true) BigDecimal posY)
      throws NotExistException {
    List<AgenciaEntity> agencias = agenciaService.getAllAgencias();
    return ResponseEntity.ok()
        .headers(HeadersUtil.defaultHeaders(correlationId))
        .body(agenciaService.getDistancia(posX, posY, agencias));
  }
}
