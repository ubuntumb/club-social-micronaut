package pol.clubsocial.controller;

import io.micronaut.http.*;
import io.micronaut.http.annotation.*;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.validation.Validated;
import jakarta.validation.Valid;
import pol.clubsocial.model.Cuota;
import pol.clubsocial.model.Socio;
import pol.clubsocial.repository.CuotaRepository;
import pol.clubsocial.repository.SocioRepository;

import java.net.URI;
import java.util.List;

@Validated
@Controller("/cuotas")
public class CuotaController {

    private final CuotaRepository repo;
    private final SocioRepository socioRepo;

    public CuotaController(CuotaRepository repo, SocioRepository socioRepo) {
        this.repo = repo;
        this.socioRepo = socioRepo;
    }

    @Get
    public List<Cuota> list() { return repo.findAll(); }

    @Get("/by-socio/{socioId}")
    public List<Cuota> bySocio(Long socioId) {
        return repo.findBySocioId(socioId);
    }

    @Get("/{id}")
    public Cuota get(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new HttpStatusException(HttpStatus.NOT_FOUND, "Cuota no encontrada"));
    }

    @Post
    public HttpResponse<Cuota> create(@Body @Valid Cuota cuota) {
        Long socioId = (cuota.getSocio() != null) ? cuota.getSocio().getId() : null;
        if (socioId == null) {
            throw new HttpStatusException(HttpStatus.BAD_REQUEST, "Debe enviar socio.id");
        }
        Socio socio = socioRepo.findById(socioId).orElseThrow(() ->
                new HttpStatusException(HttpStatus.BAD_REQUEST, "socio.id no existe"));
        cuota.setSocio(socio);
        Cuota saved = repo.save(cuota);
        return HttpResponse.created(saved).headers(h -> h.location(URI.create("/cuotas/" + saved.getId())));
    }

    @Put("/{id}")
    public Cuota update(Long id, @Body @Valid Cuota cuota) {
        Cuota actual = get(id);
        // Validar socio si envían uno nuevo
        if (cuota.getSocio() != null && cuota.getSocio().getId() != null) {
            Socio socio = socioRepo.findById(cuota.getSocio().getId()).orElseThrow(() ->
                    new HttpStatusException(HttpStatus.BAD_REQUEST, "socio.id no existe"));
            actual.setSocio(socio);
        }
        // Campos simples
        actual.setMonto(cuota.getMonto());
        actual.setVencimiento(cuota.getVencimiento());
        actual.setTipo(cuota.getTipo());
        actual.setSaldo(cuota.getSaldo());
        actual.setFechaPago(cuota.getFechaPago());
        return repo.update(actual);
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        if (!repo.existsById(id)) {
            throw new HttpStatusException(HttpStatus.NOT_FOUND, "Cuota no encontrada");
        }
        repo.deleteById(id);
        return HttpResponse.noContent();
    }
}

