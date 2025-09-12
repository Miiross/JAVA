package br.com.montadora.teste;

import javax.swing.JOptionPane;
import br.com.montadora.model.Carro;

public class TesteCarro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Carro veiculoUm = new Carro();
		
		veiculoUm.setNome(JOptionPane.showInputDialog("Digite o nome do carro: "));
		veiculoUm.setMarca(JOptionPane.showInputDialog("Digite a marca do carro: "));
		veiculoUm.setModelo(JOptionPane.showInputDialog("Digite o modelo do carro: "));
		veiculoUm.setQuantidadePortas(Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de portas do carro: ")));
		
		System.out.println(veiculoUm.getNome());
		System.out.println(veiculoUm.getMarca());
		System.out.println(veiculoUm.getModelo());
		System.out.println(veiculoUm.getQuantidadePortas());
	}

}
