package cl.servicestar.api.controller;

import cl.servicestar.api.dto.ProductoRequest;
import cl.servicestar.api.model.Producto;
import cl.servicestar.api.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Catálogo de la tienda. Leer es público; crear, editar y eliminar es solo para ADMIN
// (las reglas están en config/SecurityConfig).
@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "CRUD del catálogo de la tienda")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar el catálogo", description = "Público. Lo usa la página Tienda.")
    public List<Producto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto por id", description = "Público. Lo usa la página de detalle.")
    public Producto buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear un producto", description = "Solo ADMIN.", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(datos));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto", description = "Solo ADMIN.", security = @SecurityRequirement(name = "bearerAuth"))
    public Producto actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequest datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto", description = "Solo ADMIN.", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
