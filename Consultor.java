package polimorfismo;

public class Consultor extends Funcionario{
	
	public Consultor(String id, String nome, String telefone, String matricula, String endereco, double caucularSalario) {
		super(id, nome, telefone, matricula, endereco, caucularSalario);

	}

	@Override
	public double caucularSalario(double valorpHora, double impostos) {
		double horasTrabalhada = 120;
		double salarioBruto = (horasTrabalhada * valorpHora);
		return salarioBruto - impostos;

	}

}


	
	
	


