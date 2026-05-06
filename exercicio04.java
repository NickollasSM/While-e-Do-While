package estruturaPreCondicionada;

import java.util.Scanner;

public class exercicio04 {
	 public static void main(String[] args) {
	        Scanner ler = new Scanner(System.in);

	        int idade;
	        int maiores = 0;

	        for (int i = 1; i <= 20; i++) {
	            System.out.print("Digite a idade da pessoa " + i + ": ");
	            idade = ler.nextInt();

	            if (idade >= 18) {
	                maiores++;
	            }
	        }

	        System.out.println("Quantidade de maiores de idade: " + maiores);

	        ler.close();
	    }
	}
