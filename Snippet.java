package aula01;

import java.util.Scanner;

public class Snippet {

	public static void main(String[] args) {
		
		Scanner tuff = new Scanner(System.in);
		
		String frase="Marcelo augusto Simões Steiner";
		int tamanho=frase.length();
		tuff.close();
		System.out.println("o tamanho da frase é:");
		
		System.out.println(+tamanho+" caracteres");
		
	}
	
}
