package br.com.estudos.gerenciador_tarefas;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController 
public class HelloController {

    private final TarefaService tarefaService;

    public HelloController(TarefaService tarefaService){
        this.tarefaService = tarefaService;
    }

@GetMapping("/hello")
public String hello (){
    return "Hello World: Meu primeiro endpoint Spring Boot";
}

@GetMapping ("/tarefas")
public List<Tarefa> listarTarefas(){
    return  tarefaService.listarTarefas();
}

@PostMapping("/tarefas")
public Tarefa adicionarTarefa(@RequestBody Tarefa tarefa){
    return tarefaService.adicionarTarefa(tarefa);
}

@PutMapping ("/tarefas/{id}")
public Tarefa atulizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefa){
    return tarefaService.atualizarTarefa(id, tarefa);
 }

@DeleteMapping("/tarefas/{id}")
public boolean deletarTarefa(@PathVariable Long id) {
    return tarefaService.deletarTarefa(id);
}
}
