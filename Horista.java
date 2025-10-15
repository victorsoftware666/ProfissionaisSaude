package polimorfismo;

public class Horista extends Funcionario {

	public Horista(String id, String nome, String telefone, String matricula, String endereco, double caucularSalario) {
		super(id, nome, telefone, matricula, endereco, caucularSalario);

	}

	@Override
	public double caucularSalario(double valorpHora, double imposto) {
		double horasTrabalhadas = 120;
		double salarioBruto = (horasTrabalhadas * valorpHora);
		return salarioBruto - imposto;

	}

}
