package br.com.escola.teste;

import javax.swing.JOptionPane;

import br.com.escola.model.Funcionario;

public class TesteFuncionario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Funcionario funcionarioUm = new Funcionario();
		
		funcionarioUm.setNome(JOptionPane.showInputDialog("Digite seu nome"));
		funcionarioUm.setSetor(JOptionPane.showInputDialog("Digite seu nome"));
		
		System.out.println("Nome: \n" + funcionarioUm.getNome() + "\n");
		System.out.println("Setor: \n" + funcionarioUm.getSetor() + "\n");
	}

}
