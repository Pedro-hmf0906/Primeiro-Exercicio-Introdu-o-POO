package Projects;

import java.util.Locale;
import java.util.Scanner;

import Entities.Estudante;

public class Main_Estudante {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		String nome;
		double[] notaSemestre = new double[3];

		System.out.print("Insira o nome do aluno: ");
		nome = sc.nextLine();

		// Leitura nota por nota

		for (int i = 0; i < notaSemestre.length; i++) {

			double nota;
			int limiteMaximo;

			// Põe limite no tamanho da nota

			if (i == 0) {
				limiteMaximo = 30;
			} else {
				limiteMaximo = 35;
			}

			do {
				System.out.printf("Digite a nota %d (0 a %d): ", i + 1, limiteMaximo);
				nota = sc.nextDouble();

				if (nota < 0 || nota > limiteMaximo) {
					System.out.println("Número inválido, tente novamente!");
				}

			} while (nota < 0 || nota > limiteMaximo);

			notaSemestre[i] = nota;
		}
		
		System.out.println(nome);
		for(int i = 0; i < notaSemestre.length; i++) {
			System.out.println("Nota " + i + ": " + notaSemestre[i]);
		}
		
		Estudante aluno = new Estudante(nome);
		aluno.setNota1(notaSemestre[0]);
		aluno.setNota2(notaSemestre[1]);
		aluno.setNota3(notaSemestre[2]);
		
		System.out.println();
		System.out.println("Nota final: " + aluno.notaTotal());
		
		if(aluno.isAprovado()) {
			System.out.println("Passed !!!");
		} else {
			System.out.println("Failed...");
			System.out.println("Pontos faltando: " + aluno.pontosRestantes());
		}
		
		sc.close();
	}

}
