package br.com.escolaetec.teste;

import java.sql.Connection;

import br.com.escolaetec.conexao.Conexao;
import br.com.escolaetec.dao.AlunoDAO;
import br.com.escolaetec.dao.FuncionarioDAO;
import br.com.escolaetec.model.Aluno;
import br.com.escolaetec.model.Funcionario;

public class FuncionarioDeletar {

	public static void main(String[] args) {

		Connection con = Conexao.abrirConexao();

		Funcionario funcionario = new Funcionario();
		FuncionarioDAO funcionariodao = new FuncionarioDAO(con);////////

		funcionario.setNome("LOL");
		
		System.out.println(funcionariodao.deletar(funcionario));
		Conexao.fecharConexao(con);
	}

}
