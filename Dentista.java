package polimorfismo;

public class Dentista extends ProfissionalSaude{
	private String cro;

	public Dentista (String nome, String especializacao, int valorConsulta) {
		super(nome, especializacao, valorConsulta);
		this.cro = cro;
}
	
	public String getCro() {
		return cro;
		
	}
	
	public void setCro(String cro) {
		this.cro = cro;
		
	}
	
	@Override
	public void agendarConsulta() {
		System.out.println ("A consulta foi agendada para dia:   com o doutor:  ");
	}
	
}
