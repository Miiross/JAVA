package br.com.escolaetec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import br.com.escolaetec.model.Aluno;


public class AlunoDAO {

	private Connection con = null;

	public Connection getCon() {
		return con;
	}

	public void setCon(Connection con) {
		this.con = con;
	}

	public AlunoDAO(Connection con) {
		setCon(con);
	}

	public String inserir(Aluno aluno) {
		String sql = "insert into aluno(nome, curso) values (?,?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, aluno.getNome());
			ps.setString(2, aluno.getCurso());
			if (ps.executeUpdate() > 0) {
				return "Inserido com sucesso";
			} else {
				return "Erro inserir";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}

	// Método deletar

	public String deletar(Aluno aluno) {
		String sql = "delete from aluno where nome = (?)";
		// String sql = "delete from professor where curso = ?";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, aluno.getNome());
			if (ps.executeUpdate() > 0) {
				return "Aluno deletado com sucesso";
			} else {
				return "Erro ao deletar";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}
	
	public String deletarCurso(Aluno aluno) {
		String sql = "delete from aluno where curso = (?)";
		// String sql = "delete from professor where curso = ?";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, aluno.getCurso());
			if (ps.executeUpdate() > 0) {
				return "Curso deletado com sucesso";
			} else {
				return "Erro ao deletar";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}

	// Método deletarSemWhere

	public String deletarSemWhere(Aluno aluno) {
		String sql = "delete from aluno";
		// String sql = "delete from professor";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);

			if (ps.executeUpdate() > 0) {
				return "Aluno deletado com sucesso";
			} else {
				return "Erro ao deletar";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}

	// Método alterar da DAO

	public String modificar(Aluno aluno) {
		String sql = "update aluno set curso = (?) where nome = (?)";
		// String sql = "update professor set salario = (?) where nome = (?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, aluno.getCurso());
			ps.setString(2, aluno.getNome());
			if (ps.executeUpdate() > 0) {
				return "Curso do aluno foi alterado";
			} else {
				return "Erro ao alterar";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}

	// Método selecionar

	public ArrayList<Aluno> retornarDados() {
		String sql = "select * from aluno";
		ArrayList<Aluno> retornarAluno = new ArrayList<Aluno>();

		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			if (rs != null) {
				while (rs.next()) {////////////////////////////
					Aluno aluno = new Aluno();
					aluno.setNome(rs.getString(1));
					aluno.setCurso(rs.getString(2));
					retornarAluno.add(aluno);
				}
				return retornarAluno;
			} else {
				return null;
			}
		} catch (SQLException e) {
			return null;
		}
	}
}
 