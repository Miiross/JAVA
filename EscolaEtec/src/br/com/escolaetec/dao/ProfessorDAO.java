package br.com.escolaetec.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import br.com.escolaetec.model.Professor;

public class ProfessorDAO {
	private Connection con = null;

	public Connection getCon() {
		return con;
	}

	public void setCon(Connection con) {
		this.con = con;
	}

	public ProfessorDAO(Connection con) {
		setCon(con);
	}

	public String inserir(Professor professor) {
		String sql = "insert into professor (nome, curso) values (?,?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, professor.getNome());
			ps.setDouble(2, professor.getSalario());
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
