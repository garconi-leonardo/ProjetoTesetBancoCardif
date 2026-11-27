package br.com.teste.model;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable
public class DepartamentoFuncionario {
	
	@DatabaseField(generatedId = true)
	private Long id;
	@DatabaseField(canBeNull = false, foreign = true)
	private Funcionario funcionario;
	@DatabaseField(canBeNull = false, foreign = true)
	private Departamento departamento;
	
	public DepartamentoFuncionario() {}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Funcionario getFuncionario() {
		return funcionario;
	}
	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}
	public Departamento getDepartamento() {
		return departamento;
	}
	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}
}
