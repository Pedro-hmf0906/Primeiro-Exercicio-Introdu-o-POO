package Entities;

public class Funcionario {

	private String name;
	private double salarioBruto;

	public Funcionario(String name, double salarioBruto) {
		this.name = name;
		this.salarioBruto = salarioBruto;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalarioBruto() {
		return salarioBruto;
	}

	public void setSalarioBruto(double salarioBruto) {
		this.salarioBruto = salarioBruto;
	}

	@Override
	public String toString() {
		return "Nome: " + getName() + "/ Salario: " + getSalarioBruto();
	}

	public double calcularNovoSalario(int porcentage) {

		//Calcula o aumento
		double quantidadeAumentada = this.salarioBruto * porcentage / 100;
		
		//Insere o salario bruto + aumento
		double novoSalario = this.salarioBruto + quantidadeAumentada;
		
		//Atualiza o salário (opcional)
		this.salarioBruto = novoSalario;
		
		//Poderia ser return novoSalario;
		return salarioBruto;

	}
}
