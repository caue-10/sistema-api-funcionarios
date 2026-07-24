package br.com.caue.sistemaapi.repository;

import br.com.caue.sistemaapi.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {

}