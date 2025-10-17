package br.com.escolaetec.teste;

import br.com.escolaetec.model.Professor;

public class TesteProfessor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Professor professorUm = new Professor();
		
		professorUm.setNome("Rafa");
		
		System.out.println(professorUm.getNome());
	}

}
