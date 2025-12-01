package cl.nohayexcusa.backend.repository;

import cl.nohayexcusa.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}