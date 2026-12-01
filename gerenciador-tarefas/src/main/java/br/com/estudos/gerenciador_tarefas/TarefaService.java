package br.com.estudos.gerenciador_tarefas;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;


@Service 
public class TarefaService {

  private long proximoID = 3;

  private List<Tarefa> tarefas = new ArrayList<>( List.of( 
    new Tarefa(1L , "Estudar Java", "Revisar Arraylist", false), new Tarefa(2L ,"Estudar Spring", "Criar Primeira API", true)
  ));

  public Tarefa atualizarTarefa(Long id, Tarefa tarefa) {

    for (int i = 0; i < tarefas.size(); i++) {

        Tarefa tarefaAtual = tarefas.get(i);

        if (tarefaAtual.id().equals(id)) {

            Tarefa tarefaAtualizada = new Tarefa(tarefaAtual.id(),tarefa.titulo(),tarefa.descricao(),tarefa.concluida());

            tarefas.set(i, tarefaAtualizada);

            return tarefaAtualizada;
        }
    }
    return null;
}
  
  public boolean deletarTarefa(Long id){
    for (int i = 0; i < tarefas.size(); i++) {
      Tarefa tarefaAtual = tarefas.get(i);

      if (tarefaAtual.id().equals(id)) {
        tarefas.remove(i);
        return true;
      }
    }
    return false;
  }

  public Tarefa adicionarTarefa( Tarefa tarefa){

    Tarefa novaTarefa = new Tarefa(proximoID++,  tarefa.titulo(), tarefa.descricao(), tarefa.concluida());
    tarefas.add(novaTarefa);
    return novaTarefa;
  }

  public List<Tarefa> listarTarefas(){
    return tarefas;
  }
}
