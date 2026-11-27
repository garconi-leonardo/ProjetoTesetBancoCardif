package br.com.teste.model;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable
public class Departamento {
	
	@DatabaseField(generatedId = true)
	private Long id;
	@DatabaseField(canBeNull = false)
	private String nome;
	
	public Departamento() {}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
}
