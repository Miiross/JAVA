package br.com.escolaetec.teste;

import javax.swing.JOptionPane;

import br.com.escolaetec.model.Funcionario;

public class TesteFuncionario {

	public static void main(String[] args) {
		
		//String testeNome = JOptionPane.showInputDialog("Digite um nome");
		//System.out.println(testeNome);

		Funcionario funcionarioUm = new Funcionario();
		
		funcionarioUm.setNome(JOptionPane.showInputDialog("Digite o nome"));
		funcionarioUm.setSetor(JOptionPane.showInputDialog("Digite o setor"));
		System.out.println("O nome do funcionário é " + funcionarioUm.getNome() +
				" e o setor é " + funcionarioUm.getSetor()
				);
	}
}
