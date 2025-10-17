package br.com.montadoradois.teste;

import javax.swing.JOptionPane;

import br.com.montadoradois.model.Moto;

public class TesteMoto {

	public static void main(String[] args) {
		
		Moto motoUm = new Moto();
		
		motoUm.setMarca(JOptionPane.showInputDialog("Digite a marca da moto"));
		motoUm.setNome(JOptionPane.showInputDialog("Digite o nome da moto"));
		motoUm.setModelo(JOptionPane.showInputDialog("Digite o modelo da moto"));
		motoUm.setQuantidadeAdesivo(
				Integer.parseInt(JOptionPane.showInputDialog("Digite a " + 
		"quantidade de adesivos da moto")));

	}

}
