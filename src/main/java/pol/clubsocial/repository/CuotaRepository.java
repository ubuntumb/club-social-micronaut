package pol.clubsocial.repository;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import pol.clubsocial.model.Cuota;

import java.util.List;

@Repository
public interface CuotaRepository extends JpaRepository<Cuota, Long> {

    /**
     * Busca todas las cuotas asociadas a un socio.
     *
     * @param socioId ID del socio.
     * @return Lista de cuotas del socio.
     */
    List<Cuota> findBySocioId(Long socioId);
}
