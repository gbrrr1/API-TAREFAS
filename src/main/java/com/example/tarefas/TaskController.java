package com.example.tarefas;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    // Criar tarefa
    @PostMapping
    public ResponseEntity<Task> criar(@Valid @RequestBody Task task) {
        Task saved = repository.save(task);
        return ResponseEntity.created(URI.create("/api/tarefas/" + saved.getId())).body(saved);
    }

    // Listar as tarefas
    @GetMapping
    public List<Task> listarTodas() {
        return repository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Task buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    // Atualizar alguma tarefa
    @PutMapping("/{id}")
    public Task atualizar(@PathVariable Long id, @Valid @RequestBody Task atualizada) {
        return repository.findById(id).map(orig -> {
            orig.setNome(atualizada.getNome());
            orig.setDataEntrega(atualizada.getDataEntrega());
            orig.setResponsavel(atualizada.getResponsavel());
            return repository.save(orig);
        }).orElseThrow(() -> new TaskNotFoundException(id));
    }

    // Remover algum cadastro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        Task t = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        repository.delete(t);
        return ResponseEntity.noContent().build();
    }
}
