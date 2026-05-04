package com.task.task_api.repository;

import com.task.task_api.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITaskRepository extends JpaRepository<Task, Long> {
    //Método para paginacion
    Page<Task> findAll(Pageable pageable);

    //AGREGAMOS METODOS PARA EL FILTRADO

    // Buscar por título (contiene texto, ignorando mayúsculas)
    Page<Task> findByTitleContainingIgnoreCase(String title, Pageable pegeable);

    // Filtrar por estado (completadas o no)
    Page<Task> findByCompleted(Boolean completed, Pageable pageable);

    // Búsqueda + filtro (título Y estado)
    Page<Task> findByTitleContainingIgnoreCaseAndCompleted( String title, Boolean completed, Pageable pageable);
}
