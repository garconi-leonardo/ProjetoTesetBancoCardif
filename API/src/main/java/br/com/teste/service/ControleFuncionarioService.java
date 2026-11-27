package br.com.teste.service;

import java.util.List;

import com.google.gson.Gson;

import br.com.teste.model.Funcionario;
import br.com.teste.repository.ControleFuncionarioRepository;

public class ControleFuncionarioService {

    private static final String URL_BANCO = "jdbc:sqlite::memory:";

    private final ControleFuncionarioRepository repository = new ControleFuncionarioRepository(URL_BANCO);
    private final Gson gson = new Gson();

    public Funcionario persistirFuncionario(String json) {
        Funcionario funcionario = paraFuncionario(json);
        return repository.persistirFuncionario(funcionario) ? funcionario : null;
    }

    public boolean excluirFuncionario(String json) {
        return repository.excluirFuncionario(paraFuncionario(json));
    }

    public Funcionario recuperarFuncionario(Long id) {
        return repository.recuperarFuncionario(id);
    }

    public List<Funcionario> recuperarFuncionarios() {
        return repository.recuperarFuncionarios();
    }

    private Funcionario paraFuncionario(String json) {
        return gson.fromJson(json, Funcionario.class);
    }
}
