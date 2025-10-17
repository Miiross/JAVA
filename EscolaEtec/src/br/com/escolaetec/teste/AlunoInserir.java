package br.com.escolaetec.teste;

import java.sql.Connection;
import br.com.escolaetec.conexao.Conexao;
import br.com.escolaetec.dao.AlunoDAO;
import br.com.escolaetec.model.Aluno;

public class AlunoInserir {

	public static void main(String[] args) {

		Connection con = Conexao.abrirConexao();

		Aluno aluno = new Aluno();
		AlunoDAO alunodao = new AlunoDAO(con);////////

		aluno.setNome("LOL");
		aluno.setCurso("DSS");
		System.out.println(alunodao.inserir(aluno));
		Conexao.fecharConexao(con);
	}

}
