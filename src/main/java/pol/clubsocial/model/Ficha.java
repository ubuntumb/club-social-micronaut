package pol.clubsocial.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Ficha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombreClub;

    @NotBlank
    private String estadoAdmision;  // Ejemplo: "Activado", "Pendiente", "Rechazado"

    @OneToOne
    @JoinColumn(name = "socio_id", unique = true)
    private Socio socio;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreClub() { return nombreClub; }
    public void setNombreClub(String nombreClub) { this.nombreClub = nombreClub; }

    public String getEstadoAdmision() { return estadoAdmision; }
    public void setEstadoAdmision(String estadoAdmision) { this.estadoAdmision = estadoAdmision; }

    public Socio getSocio() { return socio; }
    public void setSocio(Socio socio) { this.socio = socio; }
}

