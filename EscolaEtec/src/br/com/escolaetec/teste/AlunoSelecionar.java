package br.com.escolaetec.teste;

import java.sql.Connection;
import java.util.ArrayList;

import br.com.escolaetec.conexao.Conexao;
import br.com.escolaetec.dao.AlunoDAO;
import br.com.escolaetec.model.Aluno;

public class AlunoSelecionar {

	public static void main(String[] args) {

		Connection con = Conexao.abrirConexao();

		AlunoDAO alunodao = new AlunoDAO(con);////////

		ArrayList<Aluno> lista = alunodao.retornarDados();
			
		if(lista != null) {
			for (Aluno aluno : lista) {
				System.out.println("Nome do aluno: " + aluno.getNome() +
						" Curso do aluno " + aluno.getCurso());
			}
		}
	}

}
