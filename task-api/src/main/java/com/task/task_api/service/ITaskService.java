package com.task.task_api.service;

import com.task.task_api.dto.TaskDto;
import com.task.task_api.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ITaskService {

    List<TaskDto> obtenerTodos();
    TaskDto crearTarea(TaskDto dto);
    TaskDto obtenerPorId(Long id);
    TaskDto actualizarTarea(Long id, TaskDto dto);
    void eliminarTarea(Long id);

    Page<TaskDto> obtenerTareasPaginado(int page, int size);
    //Busqueda avanzada por filtro
    Page<TaskDto> busquedaAvanzada(String title, Boolean completed, Pageable pageable);
}
