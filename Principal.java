package polimorfismo;

public class Principal {

	public static void main(String[] args) {
		Lobo lobo = new Lobo("Thor", "M", "Qualquer");
		lobo.emitirSom();

		Leao leao = new Leao("Simba", "M", "Qualquer");
		leao.emitirSom();

		Tigre tigre = new Tigre("Qualquer", "M", "Tigre-branco");
		tigre.emitirSom();

		Cachorro cachorro = new Cachorro("Rex", "M", "Pastor-alemão");
		cachorro.emitirSom();
		
		Gato gato = new Gato ("Tom", "M", "Qualquer");
		gato.emitirSom();
		
		
	}

}
