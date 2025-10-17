package br.com.montadoradois.teste;

import javax.swing.JOptionPane;

import br.com.montadoradois.model.Carro;

public class TesteCarro {

	public static void main(String[] args) {

		Carro carroUm = new Carro();

		// String nome = JOptionPane.showInputDialog("teste");

		carroUm.setMarca(JOptionPane.showInputDialog("Digite a marca do carro"));
		carroUm.setNome(JOptionPane.showInputDialog("Digite o nome do carro"));
		carroUm.setModelo(JOptionPane.showInputDialog("Digite o modelo do carro"));
		carroUm.setQuantidadePorta(
				Integer.parseInt(JOptionPane.showInputDialog("Digite a " + 
		"quantidade de portas do carro")));
		
		System.out.println(carroUm.getNome());
	}
}
