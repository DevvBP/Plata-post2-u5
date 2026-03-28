package com.universidad.patrones.controller;

import com.universidad.patrones.dto.LibroRequestDTO;
import com.universidad.patrones.dto.LibroResponseDTO;
import com.universidad.patrones.mapper.LibroMapper;
import com.universidad.patrones.model.Libro;
import com.universidad.patrones.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v2/libros")
@Tag(name = "Libros", description = "API para la gestión de libros usando DTOs")
public class LibroControllerV2 {

    private final LibroService libroService;
    private final LibroMapper libroMapper;

    public LibroControllerV2(LibroService libroService, LibroMapper libroMapper) {
        this.libroService = libroService;
        this.libroMapper = libroMapper;
    }

    @Operation(summary = "Listar todos los libros")
    @GetMapping
    public ResponseEntity<List<LibroResponseDTO>> listarTodos() {
        List<Libro> libros = libroService.obtenerTodos();
        List<LibroResponseDTO> dtos = libros.stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @Operation(summary = "Obtener un libro por ID")
    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> obtenerPorId(@PathVariable Long id) {
        Libro libro = libroService.obtenerPorId(id);
        return ResponseEntity.ok(libroMapper.toResponse(libro));
    }

    @Operation(summary = "Crear un nuevo libro")
    @PostMapping
    public ResponseEntity<LibroResponseDTO> crearLibro(@Valid @RequestBody LibroRequestDTO libroRequestDTO) {
        Libro libro = libroMapper.toEntity(libroRequestDTO);
        Libro libroCreado = libroService.crearLibro(libro);
        return new ResponseEntity<>(libroMapper.toResponse(libroCreado), HttpStatus.CREATED);
    }

    @Operation(summary = "Eliminar un libro por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return ResponseEntity.noContent().build();
    }
}
