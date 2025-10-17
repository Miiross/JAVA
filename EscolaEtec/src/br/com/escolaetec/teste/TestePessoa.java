package br.com.escolaetec.teste;

import br.com.escolaetec.model.Pessoa;

public class TestePessoa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Pessoa pessoaUm = new Pessoa();
		Pessoa pessoaDois = new Pessoa();
		
		pessoaUm.setNome("Rafael");
		//inserir o nome na pessoaDois
		pessoaDois.setNome("Karina");
		
		System.out.println(pessoaUm.getNome());
		//mostrar o nome da pessoaDois
		System.out.println(pessoaDois.getNome());
	}

}
