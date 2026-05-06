package estruturaPreCondicionada;

import java.util.Scanner;

public class exercicio06 {
	public static void main(String[] args) {
		String nome;
		Scanner ler = new Scanner(System.in);
		int N;

		System.out.println("Qual o seu nome?");
		nome = ler.next();
		
		System.out.println("Quantas vezes quer repeti-lo?");
		N = ler.nextInt();
		
        for (int i = 1; i <= N; i++) {
            System.out.println(nome);
        }
        ler.close();
	}
}