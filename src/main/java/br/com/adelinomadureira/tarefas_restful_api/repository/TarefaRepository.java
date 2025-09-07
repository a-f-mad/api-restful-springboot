package br.com.adelinomadureira.tarefas_restful_api.repository;

import br.com.adelinomadureira.tarefas_restful_api.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
