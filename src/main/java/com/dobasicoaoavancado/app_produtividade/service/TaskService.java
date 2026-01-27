package com.dobasicoaoavancado.app_produtividade.service;

import com.dobasicoaoavancado.app_produtividade.DTOs.request.ChamarTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.CreateTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.request.UpdateRequestTaskDto;
import com.dobasicoaoavancado.app_produtividade.DTOs.response.ResponseTaskDto;
import com.dobasicoaoavancado.app_produtividade.exceptions.TaskNotFoundException;
import com.dobasicoaoavancado.app_produtividade.model.Task;
import com.dobasicoaoavancado.app_produtividade.model.enums.StatusTask;
import com.dobasicoaoavancado.app_produtividade.repositories.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public ResponseTaskDto criarTask(CreateTaskDto dto) {
       if(taskRepository.findByTask(dto.titulo()).isPresent()){
           throw new RuntimeException();
       }

        Task task = new Task();
        task.setTitulo(dto.titulo());
        task.setPriority(dto.priority());

        taskRepository.save(task);

        return new ResponseTaskDto(
                task.getId(),
                task.getTitulo(),
                task.getStatus()
        );
    }

    public ResponseTaskDto procurarTask(ChamarTaskDto dto) {
         Task task = taskRepository.findById(dto.id()).orElseThrow(() -> new TaskNotFoundException("Task não autorizada"));

        task.setId(dto.id());
        task.setTitulo(dto.titulo());
        task.setStatus(StatusTask.INICIAR);

         return new ResponseTaskDto(
                 task.getId(),
                 task.getTitulo(),
                 task.getStatus()
         );
    }


    public UpdateRequestTaskDto alterarTask(UpdateRequestTaskDto dto){
        Task task = taskRepository.findByTask(dto.name()).orElseThrow(() -> new TaskNotFoundException
                ("Esta task, não existe para alterar"));

        task.setStatus(StatusTask.EM_ANDAMENTO);
        task.setTitulo(dto.name());

        taskRepository.save(task);

        return new UpdateRequestTaskDto(
                task.getStatus(),
                task.getTitulo()
             );
    }
}
