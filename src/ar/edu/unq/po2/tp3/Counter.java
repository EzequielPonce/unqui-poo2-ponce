package ar.edu.unq.po2.tp3;

import java.util.ArrayList;

public class Counter {
	
	private ArrayList<Integer> numeros = new ArrayList<Integer>();

	public Counter(ArrayList<Integer> numeros) {
		super();
		this.numeros = numeros;
	}
	
	public int contadorPares() {
		
		int contador = 0 ;
		for (int n:numeros) {
			if(n % 2 == 0) {
				contador++;
			}
		}
		return contador;
	}
	
	public int contadorImpares() {
		
		int contador = 0 ;
		for (int n:numeros) {
			if ( n % 2 !=0) {
				contador++;
			}
		}
		return contador;
	}
	
	public int contadorMultiplos(int numero) {
		
		int contador = 0 ;
		for (int n:numeros) {
			if (n % numero == 0) {
				contador++;
			}
		}
		return contador;
	}

}
