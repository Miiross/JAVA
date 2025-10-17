package br.com.escolaetec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.escolaetec.model.Aluno;

public class CRUD {
	private Connection con = null;

	public Connection getCon() {
		return con;
	}

	public void setCon(Connection con) {
		this.con = con;
	}

	public CRUD(Connection con) {
		setCon(con);
	}

	public String inserir(Aluno aluno) {
		String sql = "insert into aluno (nome, curso) values (?,?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, aluno.getNome());
			ps.setString(2, aluno.getCurso());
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
}
