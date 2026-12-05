package cl.servicestar.api.repository;

import cl.servicestar.api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Catálogo en el orden en que se agregaron los productos.
    List<Producto> findAllByOrderByIdAsc();
}
