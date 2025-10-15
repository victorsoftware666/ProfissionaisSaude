package polimorfismo;

public class Funcionario {
	private String id;
	private String nome;
	private String telefone;
	private String matricula;
	private String endereco;
	private double caucularSalario;
	
	public Funcionario (String id, String nome, String telefone, String matricula, String endereco, double caucularSalario) {
	this.id = id;
	this.nome = nome;
	this.telefone = telefone;
	this.matricula = matricula;
	this.endereco = endereco;
	this.caucularSalario = caucularSalario;
}
	public void quantidadeHoras() {
		System.out.println("Quantidade de horas trabalhadas");
	}
	public double caucularSalario(double salarioBruto, double impostos) {
		System.out.println("Caucular Salário");
	
	

}
	
}
