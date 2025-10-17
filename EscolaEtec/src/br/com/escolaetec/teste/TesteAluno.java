package br.com.escolaetec.teste;

import br.com.escolaetec.model.Aluno;

public class TesteAluno {

	public static void main(String[] args) {
		
		Aluno alunoUm = new Aluno();
		
		alunoUm.setNome("Rafael Ronqui");
		alunoUm.setCurso("DS");

		System.out.println(alunoUm.getNome());
		System.out.println(alunoUm.getCurso());
	}
}
