package estruturaPreCondicionada;

import java.util.Scanner;

public class exercicio03 {
	public static void main (String [] args) {
		String nome;
		Scanner ler = new Scanner(System.in);
		 System.out.println("qual o seu nome?");
		 nome = ler.next();
		 
		 for (int i = 1; i <= 10; i++){
			 System.out.println(nome);
	}
}
}