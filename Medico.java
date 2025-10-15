package polimorfismo;

public class Medico extends ProfissionalSaude {

	private String crm;

	public Medico(String nome, String especializacao, int valorConsulta, String crm) {
		super(nome, especializacao, valorConsulta);
		this.crm = crm;
	}

	public String getCrm() {
		return crm;
	}

	public void setCrm(String crm) {
		this.crm = crm;
	}

	@Override
	public void agendarConsulta() {
		System.out.println("A consulta será realizada na data de: ");
	}

}
