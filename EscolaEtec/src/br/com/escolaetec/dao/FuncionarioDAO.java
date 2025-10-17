package br.com.escolaetec.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.escolaetec.model.Aluno;
import br.com.escolaetec.model.Funcionario;

public class FuncionarioDAO {
	private Connection con = null;

	public Connection getCon() {
		return con;
	}

	public void setCon(Connection con) {
		this.con = con;
	}

	public FuncionarioDAO(Connection con) {
		setCon(con);
	}

	public String inserir(Funcionario funcionario) {
		String sql = "insert into funcionario (nome, setor) values (?,?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, funcionario.getNome());
			ps.setString(2, funcionario.getSetor());
			if(ps.executeUpdate() > 0) {
				return "Inserir com sucesso";
				
			}
			else {
				return "Erro ao inserir";
			}
			}
			catch (SQLException e) {
				return e.getMessage();
			}
		
	}
	
	public String deletar(Funcionario funcionario) {
		String sql = "delete from funcionario where nome = (?)";
		// String sql = "delete from professor where curso = ?";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, funcionario.getNome());
			if (ps.executeUpdate() > 0) {
				return "Funcionario deletado com sucesso";
			} else {
				return "Erro ao deletar";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}
	
	public String modificar(Funcionario funcionario) {
		String sql = "update funcionario set setor = (?) where nome = (?)";
		// String sql = "update professor set salario = (?) where nome = (?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, funcionario.getSetor());
			ps.setString(2, funcionario.getNome());
			if (ps.executeUpdate() > 0) {
				return "Setor do funcionario foi alterado";
			} else {
				return "Erro ao alterar";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}
	
}
