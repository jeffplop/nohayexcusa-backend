package cl.nohayexcusa.backend.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "boleta")
public class Boleta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDateTime fecha;
    private Integer total;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private User usuario;

    // NUEVO: Relación para ver los detalles
    @OneToMany(mappedBy = "boleta", fetch = FetchType.EAGER)
    private List<DetalleBoleta> detalles;

    public Boleta() {}

    public Boleta(User usuario, Integer total) {
        this.usuario = usuario;
        this.total = total;
        this.fecha = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }
    public User getUsuario() { return usuario; }
    public void setUsuario(User usuario) { this.usuario = usuario; }
    public List<DetalleBoleta> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleBoleta> detalles) { this.detalles = detalles; }
}