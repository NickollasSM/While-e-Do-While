package estruturaPreCondicionada;

import java.util.Scanner;

public class desafioFinal {
	public static void main(String [] args) {
		        Scanner ler = new Scanner(System.in);
		        char[] gabarito = {'A','B','C','D','E','E','D','C','B','A'};

		        int totalAlunos = 0;
		        int somaNotas = 0;
		        String continuar;

		        do {
		            int acertos = 0;

		            System.out.println("\n--- Novo Aluno ---");
		            
		            for (int i = 0; i < 10; i++) {
		                System.out.print("Resposta da questão " + (i + 1) + ": ");
		                char resposta = ler.next().toUpperCase().charAt(0);

		                if (resposta == gabarito[i]) {
		                    acertos++;
		                }
		            }

		            System.out.println("Total de acertos: " + acertos);

		            somaNotas += acertos;
		            totalAlunos++;

		            System.out.print("Outro aluno vai utilizar o sistema? (S/N): ");
		            continuar = ler.next().toUpperCase();

		        } while (continuar.equals("S"));
		        
		        double media = (double) somaNotas / totalAlunos;

		        System.out.println("\n=== RESULTADO FINAL ===");
		        System.out.println("Total de alunos: " + totalAlunos);
		        System.out.println("Média da turma: " + media);

		        ler.close();
		    }
	}
