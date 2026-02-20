package controller;

public class MenorValorController {
	
	public MenorValorController() {
		super();
	}
	
	public int menorValor(int[] vet, int tamanho, int menorV) {
		//condição de parada caso tenha percorrido todo  o vetor
		if(tamanho == 0) {
			return menorV;
		} 
		/* Verifica se o valor do vetor (índice --> "tamanho - 1") 
		é menor que o armazenado na variável "menor".*/
		if (vet[tamanho - 1] < menorV) {
            menorV = vet[tamanho - 1];
		}
		
		return menorValor(vet, tamanho - 1, menorV);
	}

}
