package Projects;

import java.util.Locale;
import java.util.Scanner;

import Entities.Funcionario;

public class Main_Funcionario {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		
		String name;
		double salarioBruto;
		int taxa;
		
		System.out.print("Digite o nome do funcionário: ");
		name = sc.nextLine();
		System.out.print("Digite o salário do funcionário: ");
		salarioBruto = sc.nextDouble();
		
		Funcionario funcionario = new Funcionario(name, salarioBruto);
		
		System.out.println(funcionario);

		System.out.println();
		
		System.out.print("Insira a taxa de juros que o funcionário receberá: ");
		taxa = sc.nextInt();
		
		System.out.println();
		
		System.out.println("Novo valor com os juros: " +funcionario.calcularNovoSalario(taxa));
		
		System.out.println();
		
		System.out.print("Updated data: ");
		System.out.println(funcionario);
		
		sc.close();
	}

}
