package br.com.montadora.teste;

import javax.swing.JOptionPane;

import br.com.montadora.model.Moto;

public class TesteMoto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Moto veiculoUm = new Moto();
		
		veiculoUm.setNome(JOptionPane.showInputDialog("Digite o nome do carro: "));
		veiculoUm.setMarca(JOptionPane.showInputDialog("Digite a marca do carro: "));
		veiculoUm.setModelo(JOptionPane.showInputDialog("Digite o modelo do carro: "));
		veiculoUm.setQuantidadeAdesivo(Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de portas do carro: ")));
		
		System.out.println("nome da moto: " + veiculoUm.getNome() + "\n");
		System.out.println("nome da marca: " + veiculoUm.getMarca() + "\n");
		System.out.println("nome do modelo: " + veiculoUm.getModelo() + "\n");
		System.out.println("Quantidade de adesivos: " + veiculoUm.getQuantidadeAdesivo() + "\n");
	}

}
