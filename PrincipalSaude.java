package polimorfismo;

public class PrincipalSaude  {

		public static void main(String[] args) {
			Medico medico = new Medico("Osório", "Pediatra",  500, "1");
			medico.agendarConsulta();
			System.out.println("O doutor que irá realizar sua consulta é:  " + medico.getNome());
			System.out.println("A consulta será no valor de:  " + medico.getValorConsulta());
			System.out.println("Seu id é: " + medico.getCrm());
			
			
			
			Dentista dentista = new Dentista("Carlos", "Dentista", 1250 , "2");
			dentista.agendarConsulta();
			System.out.println("O doutor que ira realizar a consulta é: " + dentista.getNome());;
			System.out.println("A consulta custará:" + dentista.getValorConsulta());
			System.out.println("Seu id é : " + dentista.getCro());
			System.out.println("Seu doutorado é: " + dentista.getEspecializacao());
			
			
			
			Fisioterapeuta fisioterapeuta = new Fisioterapeuta("Vladimir", "Fisioterapeuta", 800, "3");
			fisioterapeuta.agendarConsulta();
			System.out.println("O doutor que ira realizar a consulta é: " + fisioterapeuta.getNome());
			System.out.println("Seu doutorado é de : " + fisioterapeuta.getEspecializacao());
			System.out.println("A consulta custará:" + fisioterapeuta.getValorConsulta());
			System.out.println("Seu id: " + fisioterapeuta.getCrefito());
		}

	}
