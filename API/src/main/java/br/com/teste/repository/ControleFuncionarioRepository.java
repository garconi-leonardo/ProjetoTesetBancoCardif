package br.com.teste.repository;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import br.com.teste.model.Funcionario;

public class ControleFuncionarioRepository {

    private static final Logger LOGGER = Logger.getLogger(ControleFuncionarioRepository.class.getName());

    private final Dao<Funcionario, Long> dao;

    public ControleFuncionarioRepository(String url) {
        try {
            ConnectionSource conexao = new JdbcConnectionSource(url);
            TableUtils.createTableIfNotExists(conexao, Funcionario.class);
            this.dao = DaoManager.createDao(conexao, Funcionario.class);
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível conectar ao banco de dados", e);
        }
    }

    public boolean persistirFuncionario(Funcionario funcionario) {
        try {
            dao.createOrUpdate(funcionario);
            return true;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao salvar funcionário", e);
            return false;
        }
    }

    public Funcionario recuperarFuncionario(Long id) {
        try {
            return dao.queryForId(id);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao buscar funcionário " + id, e);
            return null;
        }
    }

    public boolean excluirFuncionario(Funcionario funcionario) {
        try {
            return dao.deleteById(funcionario.getId()) == 1;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao excluir funcionário", e);
            return false;
        }
    }

    public List<Funcionario> recuperarFuncionarios() {
        try {
            return dao.queryForAll();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao listar funcionários", e);
            return Collections.emptyList();
        }
    }
}
