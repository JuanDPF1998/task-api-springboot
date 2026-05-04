package com.task.task_api.controller;

import com.task.task_api.dto.TaskDto;
import com.task.task_api.model.Task;
import com.task.task_api.service.TaskServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskServiceImpl service;

    @GetMapping
    public ResponseEntity<List<TaskDto>> listar(){
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @PostMapping
    public ResponseEntity<TaskDto> crear(@Valid @RequestBody TaskDto dto){
        return  new ResponseEntity<>(service.crearTarea(dto), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> obtenerRegistro(@PathVariable Long id){
        return ResponseEntity.ok(service.obtenerPorId(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> actualizar(@PathVariable Long id, @Valid @RequestBody TaskDto dto){
        return ResponseEntity.ok(service.actualizarTarea(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<TaskDto>> listarPaginado(
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "5")int size){
        return ResponseEntity.ok(service.obtenerTareasPaginado(page, size));
    }

    /*
    buscar + filtrado
     */
    @GetMapping("/buscar-avanzado")
    public ResponseEntity<Page<TaskDto>> busquedaAvanzada(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean completed,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size){

        //Configurar ordenamiento
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable =  PageRequest.of(page, size, sort);
        Page<TaskDto> tasks = service.busquedaAvanzada(title, completed, pageable);

        return ResponseEntity.ok(tasks);
    }
}
