package br.com.escola.teste;

import br.com.escola.model.Aluno;

public class TesteAluno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aluno alunoUm = new Aluno();
		
		alunoUm.setNome("Zero");
		alunoUm.setCurso("DS");
		
		System.out.println(alunoUm.getNome());
		System.out.println(alunoUm.getCurso());
	}

}
