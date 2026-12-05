package cl.servicestar.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Datos que el administrador envía al crear o editar un producto.
// Son las mismas reglas que valida el formulario de React.
public record ProductoRequest(

        @NotBlank(message = "El nombre es obligatorio.")
        @Size(min = 3, max = 150, message = "El nombre debe tener entre 3 y 150 caracteres.")
        String nombre,

        @NotBlank(message = "La descripción es obligatoria.")
        @Size(min = 10, max = 2000, message = "La descripción debe tener entre 10 y 2000 caracteres.")
        String descripcion,

        @NotBlank(message = "La categoría es obligatoria.")
        @Size(max = 80, message = "La categoría no puede superar los 80 caracteres.")
        String categoria,

        @NotBlank(message = "La marca es obligatoria.")
        @Size(max = 80, message = "La marca no puede superar los 80 caracteres.")
        String marca,

        // Opcional.
        @Size(max = 60, message = "La etiqueta no puede superar los 60 caracteres.")
        String etiqueta,

        @NotBlank(message = "La imagen es obligatoria.")
        @Size(max = 500, message = "La URL de la imagen no puede superar los 500 caracteres.")
        @Pattern(regexp = "^https?://\\S+$", message = "La imagen debe ser una URL que empiece con http:// o https://")
        String imagen
) {
}
