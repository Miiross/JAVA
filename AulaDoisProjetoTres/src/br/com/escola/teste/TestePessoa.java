package br.com.escola.teste;

import br.com.escola.model.Pessoa;

public class TestePessoa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Pessoa pessoaUm = new Pessoa();
		Pessoa pessoaDois = new Pessoa();
		
		pessoaUm.setNome("Rodrigo");
		pessoaDois.setNome("Zero");
		
		
		System.out.println(pessoaUm.getNome());
		System.out.println(pessoaDois.getNome());
	}

}
