package Entities;

public class Estudante {

	private String nomeAluno;
	private double nota1, nota2, nota3;

	public Estudante(String nomeAluno) {
		this.nomeAluno = nomeAluno;
	}

	public String getNomeAluno() {
		return nomeAluno;
	}

	public void setNomeAluno(String nomeAluno) {
		this.nomeAluno = nomeAluno;
	}

	public double getNota1() {
		return nota1;
	}

	public void setNota1(double nota1) {
		this.nota1 = nota1;
	}

	public double getNota2() {
		return nota2;
	}

	public void setNota2(double nota2) {
		this.nota2 = nota2;
	}

	public double getNota3() {
		return nota3;
	}

	public void setNota3(double nota3) {
		this.nota3 = nota3;
	}

	//Soma todas as notas
	public double notaTotal() {

		return nota1 + nota2 + nota3;

	}

	//Boolean pra comprovar se foi aprovado, ou não
	public boolean isAprovado() {

		return notaTotal() >= 60;

	}
	
	//Cálcula os pontos restantes
	public double pontosRestantes() {
		if (notaTotal() >= 60) {
			return 0.0;
		} else {
			return 60 - notaTotal();
		}
	}

}
