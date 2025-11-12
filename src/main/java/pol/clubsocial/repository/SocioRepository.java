package pol.clubsocial.repository;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import pol.clubsocial.model.Socio;

import java.util.Optional;

@Repository
public interface SocioRepository extends JpaRepository<Socio, Long> {

    /**
     * Busca un socio por su documento de identidad.
     *
     * @param documento El número de documento del socio.
     * @return Un Optional que contiene el socio si se encuentra.
     */
    Optional<Socio> findByDocumento(String documento);

    /**
     * Verifica si ya existe un socio con el documento dado.
     *
     * @param documento El número de documento del socio.
     * @return true si existe, false en caso contrario.
     */
    boolean existsByDocumento(String documento);
}


