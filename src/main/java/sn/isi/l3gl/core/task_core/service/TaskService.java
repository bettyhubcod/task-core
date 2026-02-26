package sn.isi.l3gl.core.task_core.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.isi.l3gl.core.task_core.entite.Status;
import sn.isi.l3gl.core.task_core.entite.Task;
import sn.isi.l3gl.core.task_core.repository.TaskRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
    }
    public List<Task> listTasks(){
        return taskRepository.findAll();
    }
    public void updateStatus(Long id, String newStatusStr) {
        Optional<Task> taskOpt = taskRepository.findById(id);

// Vérifie si la valeur existe
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get(); // récupère la valeur réelle
            Status newStatus = Status.valueOf(newStatusStr);
            task.setStatus(newStatus);
            taskRepository.save(task);
        } else {
            throw new RuntimeException("Task introuvable");
        }

    }

    public long countCompletedTasks() {
        return taskRepository.countByStatus(Status.DONE);
    }
}
