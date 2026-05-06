package estruturaPreCondicionada;

import java.util.Scanner;

public class exercicio05 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero;
		int soma = 0;

		int i = 1;
		while (i <= 10) {
			System.out.print("Digite um numero: ");
			numero = ler.nextInt();
			i++;
			i = 1;
		
		while (i <= 15) {
				soma = soma + i;
				i++;
			}

			System.out.println("Soma: " + soma);

			ler.close();
		}
	}
}