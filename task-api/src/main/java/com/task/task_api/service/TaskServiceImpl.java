package com.task.task_api.service;

import com.task.task_api.dto.TaskDto;
import com.task.task_api.model.Task;
import com.task.task_api.repository.ITaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements ITaskService{

    @Autowired
    private ITaskRepository repository;

    private TaskDto toDto(Task task){
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted(),
                task.getCreatedAt()
        );
    }
    private Task toEntity(TaskDto dto){
        Task task = new Task();
        task.setId(dto.getId());
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCompleted(dto.getCompleted() != null ? dto.getCompleted() : false);
        task.setCreatedAt(dto.getCreatedAt() == null ? LocalDateTime.now() : dto.getCreatedAt());
        return task;
    }
    @Override
    public List<TaskDto> obtenerTodos() {
        return repository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TaskDto crearTarea(TaskDto dto) {
        if(dto.getTitle() == null || dto.getTitle().trim().isEmpty()){
            throw  new RuntimeException("El titulo no puede estar vacío");
        }
        Task task = toEntity(dto);
        return toDto(repository.save(task));
    }

    @Override
    public TaskDto obtenerPorId(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
        return toDto(task);
    }

    @Override
    public TaskDto actualizarTarea(Long id, TaskDto dto) {
        Task task = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Tarea no encontrada"));
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCompleted(dto.getCompleted());
        return toDto(repository.save(task));
    }

    @Override
    public void eliminarTarea(Long id) {
        if(!repository.existsById(id)){
            throw  new RuntimeException("Tarea no encontrada");
        }else{
            repository.deleteById(id);
        }
    }

    @Override
    public Page<TaskDto> obtenerTareasPaginado(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Task> tasksPage = repository.findAll(pageable);
        return tasksPage.map(this::toDto);
    }

    @Override
    public Page<TaskDto> busquedaAvanzada(String title, Boolean completed,  Pageable pageable) {
        Page<Task> taskPage;

        if(title != null && completed != null){
            //Titulo + estado
         taskPage = repository.findByTitleContainingIgnoreCaseAndCompleted(title, completed, pageable);

         //Solo titulo
        }else if(title != null){
            taskPage = repository.findByTitleContainingIgnoreCase(title, pageable);
        }

        //Solo estado
        else if (completed != null) {
            taskPage = repository.findByCompleted(completed ,pageable);

            //Sin filtro
        }else{
            taskPage = repository.findAll(pageable);
        }
        return taskPage.map(this::toDto);
    }
}
