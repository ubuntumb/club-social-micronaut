package pol.clubsocial.repository;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import pol.clubsocial.model.Ficha;

import java.util.List;

@Repository
public interface FichaRepository extends JpaRepository<Ficha, Long> {

    /**
     * Busca fichas por el ID del socio (clave foránea socio.id).
     *
     * @param socioId ID del socio.
     * @return Lista de fichas asociadas al socio.
     */
    List<Ficha> findBySocioId(Long socioId);
}
