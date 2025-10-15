package polimorfismo;

public class ProfissionalSaude {
	private String nome;
	private String especializacao;
	private int valorConsulta;

	public ProfissionalSaude(String nome, String especialidade, int valorConsulta) {
		this.nome = nome;
		this.especializacao = especializacao;
		this.valorConsulta = valorConsulta;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEspecialidade() {
		return especializacao;
	}

	public void setEspecialidade() {
		this.especializacao = especializacao;
	}

	public int getValorConsulta() {
		return valorConsulta;
	}

	public void setValorConsulta(int valorConsulta) {
		this.valorConsulta = valorConsulta;
	}

	public void agendarConsulta() {
		System.out.println("Consulta para dia 25-10-2025");
	}
}
