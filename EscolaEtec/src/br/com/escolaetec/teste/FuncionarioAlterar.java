package br.com.escolaetec.teste;

import java.sql.Connection;

import br.com.escolaetec.conexao.Conexao;
import br.com.escolaetec.dao.AlunoDAO;
import br.com.escolaetec.dao.FuncionarioDAO;
import br.com.escolaetec.model.Aluno;
import br.com.escolaetec.model.Funcionario;

public class FuncionarioAlterar {

	public static void main(String[] args) {

		Connection con = Conexao.abrirConexao();

		Funcionario funcionario = new Funcionario();
		FuncionarioDAO funcionario = new FuncionarioDAO(con);////////

		funcionario.setNome("Rafa");
		funcionario.setSetor("ADM");
		System.out.println(funcionariodao.modificar(funcionario));
		Conexao.fecharConexao(con);
	}

}
