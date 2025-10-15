package polimorfismo;

public class Fisioterapeuta extends ProfissionalSaude {
	private String crefito;

	public Fisioterapeuta(String nome, String especializacao, int valorConsulta, String crefito) {
		super(nome, especializacao, valorConsulta);
		this.crefito = crefito;
	}
	
	
	public String crefito() {
		return crefito;
	}
	public void setCrefito(String crefito) {
		this.crefito = crefito;
	}

	@Override
	public void agendarConsulta() {
		System.out.println("A consulta foi agendada para dia:    com o doutor:  ");

	}

}
