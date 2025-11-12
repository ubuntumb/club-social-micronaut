package pol.clubsocial.controller;

import io.micronaut.http.*;
import io.micronaut.http.annotation.*;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.validation.Validated;
import jakarta.validation.Valid;
import pol.clubsocial.model.Socio;
import pol.clubsocial.repository.SocioRepository;

import java.net.URI;
import java.util.List;

@Validated
@Controller("/socios")
public class SocioController {

    private final SocioRepository repo;

    public SocioController(SocioRepository repo) {
        this.repo = repo;
    }

    @Get
    public List<Socio> list() {
        return repo.findAll();
    }

    @Get("/{id}")
    public Socio get(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new HttpStatusException(HttpStatus.NOT_FOUND, "Socio no encontrado"));
    }

    @Get("/by-documento/{documento}")
    public Socio byDocumento(String documento) {
        return repo.findByDocumento(documento).orElseThrow(() ->
                new HttpStatusException(HttpStatus.NOT_FOUND, "Documento no registrado"));
    }

    @Post
    public HttpResponse<Socio> create(@Body @Valid Socio socio) {
        if (repo.existsByDocumento(socio.getDocumento())) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Documento ya existe");
        }
        Socio saved = repo.save(socio);
        return HttpResponse.created(saved).headers(h -> h.location(URI.create("/socios/" + saved.getId())));
    }

    @Put("/{id}")
    public Socio update(Long id, @Body @Valid Socio socio) {
        Socio actual = get(id);
        // si cambia documento, validar duplicados
        if (!actual.getDocumento().equals(socio.getDocumento())
                && repo.existsByDocumento(socio.getDocumento())) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Documento ya existe");
        }
        socio.setId(actual.getId());
        return repo.update(socio);
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        if (!repo.existsById(id)) {
            throw new HttpStatusException(HttpStatus.NOT_FOUND, "Socio no encontrado");
        }
        repo.deleteById(id);
        return HttpResponse.noContent();
    }
}

