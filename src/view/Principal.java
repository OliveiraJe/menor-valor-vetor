package view;

import java.util.Random;
import java.util.Arrays;
import controller.MenorValorController;

public class Principal {

	public static void main(String[] args) {
		MenorValorController menor = new MenorValorController();
		Random random = new Random();
		
		String reset = "\u001B[0m";
		String verde = "\u001B[32m";
		
		int i;
		int [] vet = new int[10];
		int tamanho = vet.length;
		
		for(i=0; i<vet.length; i++) {
			vet[i] = random.nextInt(50);
		}
		
		int ultimoValor = vet[tamanho - 1];
		
		int res = menor.menorValor(vet, tamanho, ultimoValor);
		
		System.out.println("Vetor gerado: " + Arrays.toString(vet));
		System.out.println("Menor valor do vetor: "+verde+res+reset);
	}

}
