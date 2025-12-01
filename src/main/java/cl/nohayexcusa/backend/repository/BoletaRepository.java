package cl.nohayexcusa.backend.repository;

import cl.nohayexcusa.backend.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoletaRepository extends JpaRepository<Boleta, Long> {
}