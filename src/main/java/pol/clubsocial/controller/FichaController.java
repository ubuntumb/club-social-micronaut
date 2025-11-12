package pol.clubsocial.controller;

import io.micronaut.http.*;
import io.micronaut.http.annotation.*;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.validation.Validated;
import jakarta.validation.Valid;
import pol.clubsocial.model.Ficha;
import pol.clubsocial.model.Socio;
import pol.clubsocial.repository.FichaRepository;
import pol.clubsocial.repository.SocioRepository;

import java.net.URI;
import java.util.List;

@Validated
@Controller("/fichas")
public class FichaController {

    private final FichaRepository repo;
    private final SocioRepository socioRepo;

    public FichaController(FichaRepository repo, SocioRepository socioRepo) {
        this.repo = repo;
        this.socioRepo = socioRepo;
    }

    @Get
    public List<Ficha> list() { return repo.findAll(); }

    @Get("/by-socio/{socioId}")
    public List<Ficha> bySocio(Long socioId) {
        return repo.findBySocioId(socioId);
    }

    @Get("/{id}")
    public Ficha get(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new HttpStatusException(HttpStatus.NOT_FOUND, "Ficha no encontrada"));
    }

    // Crear ficha para un socio específico
    @Post("/{socioId}")
    public HttpResponse<Ficha> create(Long socioId, @Body @Valid Ficha ficha) {
        Socio socio = socioRepo.findById(socioId).orElseThrow(() ->
                new HttpStatusException(HttpStatus.BAD_REQUEST, "socioId no existe"));
        ficha.setSocio(socio);
        Ficha saved = repo.save(ficha);
        return HttpResponse.created(saved).headers(h -> h.location(URI.create("/fichas/" + saved.getId())));
    }

    @Put("/{id}")
    public Ficha update(Long id, @Body @Valid Ficha ficha) {
        Ficha actual = get(id);
        actual.setNombreClub(ficha.getNombreClub());
        actual.setEstadoAdmision(ficha.getEstadoAdmision());
        // Si envían socio en el body, se puede actualizar la relación:
        if (ficha.getSocio() != null && ficha.getSocio().getId() != null) {
            Socio socio = socioRepo.findById(ficha.getSocio().getId()).orElseThrow(() ->
                    new HttpStatusException(HttpStatus.BAD_REQUEST, "socio.id no existe"));
            actual.setSocio(socio);
        }
        return repo.update(actual);
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        if (!repo.existsById(id)) {
            throw new HttpStatusException(HttpStatus.NOT_FOUND, "Ficha no encontrada");
        }
        repo.deleteById(id);
        return HttpResponse.noContent();
    }
}
