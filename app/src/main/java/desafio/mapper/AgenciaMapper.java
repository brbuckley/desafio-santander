package desafio.mapper;

import desafio.api.model.agencia.AgenciaRequest;
import desafio.api.model.agencia.AgenciaResponse;
import desafio.persistence.domain.AgenciaEntity;
import org.springframework.stereotype.Component;

/** Mapper for Agencia related objects. */
@Component
public class AgenciaMapper {

  /**
   * Parses from AgenciaRequest to AgenciaEntity.
   *
   * @param entity Agencia Entity.
   * @param request Agencia Request.
   */
  public void toEntity(AgenciaEntity entity, AgenciaRequest request) {
    entity.setNome(request.getNome());
    entity.setPosX(request.getPosX());
    entity.setPosY(request.getPosY());
  }

  /**
   * Parses from AgenciaEntity to AgenciaResponse.
   *
   * @param entity Agencia Entity.
   * @return Agencia Response.
   */
  public AgenciaResponse fromEntity(AgenciaEntity entity) {
    AgenciaResponse response =
        AgenciaResponse.builder()
            .id(entity.getId())
            .nome(entity.getNome())
            .posX(entity.getPosX())
            .posY(entity.getPosY())
            .build();
    return response;
  }
}
