package cl.nohayexcusa.backend.repository;

import cl.nohayexcusa.backend.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}