package br.com.escolaetec.teste;

import java.sql.Connection;

import br.com.escolaetec.conexao.Conexao;
import br.com.escolaetec.dao.AlunoDAO;
import br.com.escolaetec.model.Aluno;

public class AlunoDeletarSemWhere {
	public static void main(String[] args) {

		Connection con = Conexao.abrirConexao();

		Aluno aluno = new Aluno();
		AlunoDAO alunodao = new AlunoDAO(con);////////
		
		System.out.println(alunodao.deletarSemWhere(aluno));
		Conexao.fecharConexao(con);
	}

}
