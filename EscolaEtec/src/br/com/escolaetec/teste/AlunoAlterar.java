package br.com.escolaetec.teste;

import java.sql.Connection;
import br.com.escolaetec.conexao.Conexao;
import br.com.escolaetec.dao.AlunoDAO;
import br.com.escolaetec.model.Aluno;

public class AlunoAlterar {

	public static void main(String[] args) {

		Connection con = Conexao.abrirConexao();

		Aluno aluno = new Aluno();
		AlunoDAO alunodao = new AlunoDAO(con);////////

		aluno.setNome("Rafa");
		aluno.setCurso("ADM");
		System.out.println(alunodao.modificar(aluno));
		Conexao.fecharConexao(con);
	}

}
