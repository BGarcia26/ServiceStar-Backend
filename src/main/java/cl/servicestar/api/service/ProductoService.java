package cl.servicestar.api.service;

import cl.servicestar.api.dto.ProductoRequest;
import cl.servicestar.api.exception.RecursoNoEncontradoException;
import cl.servicestar.api.model.Producto;
import cl.servicestar.api.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Lógica del catálogo de la tienda.
@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    // READ: catálogo completo.
    @Transactional(readOnly = true)
    public List<Producto> listar() {
        return repository.findAllByOrderByIdAsc();
    }

    // READ: un producto por id. Si no existe, responde 404.
    @Transactional(readOnly = true)
    public Producto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto con id " + id + "."));
    }

    // CREATE
    @Transactional
    public Producto crear(ProductoRequest datos) {
        Producto producto = new Producto();
        copiarDatos(datos, producto);
        return repository.save(producto);
    }

    // UPDATE
    @Transactional
    public Producto actualizar(Long id, ProductoRequest datos) {
        Producto producto = buscarPorId(id);
        copiarDatos(datos, producto);
        return repository.save(producto);
    }

    // DELETE
    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscarPorId(id));
    }

    // Copia los datos recibidos a la entidad, quitando espacios sobrantes.
    private void copiarDatos(ProductoRequest datos, Producto producto) {
        producto.setNombre(datos.nombre().trim());
        producto.setDescripcion(datos.descripcion().trim());
        producto.setCategoria(datos.categoria().trim());
        producto.setMarca(datos.marca().trim());
        String etiqueta = datos.etiqueta() == null ? "" : datos.etiqueta().trim();
        producto.setEtiqueta(etiqueta.isEmpty() ? null : etiqueta);
        producto.setImagen(datos.imagen().trim());
    }
}
