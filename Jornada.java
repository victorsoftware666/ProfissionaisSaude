package polimorfismo;

public class Jornada extends Funcionario{
	

	public Jornada(String id, String nome, String telefone, String matricula, String endereco, double caucularSalario) {
		super(id, nome, telefone, matricula, endereco, caucularSalario);
}
	
	@Override
	public double caucularSalario(double valorpHora, double impostos) {
		double horasTrabalhadas = 120;
		double salarioBruto = (horasTrabalhadas * valorpHora);
		return salarioBruto - impostos;

	
	}
	
	
}
