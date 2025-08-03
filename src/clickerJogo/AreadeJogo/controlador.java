package clickerJogo.AreadeJogo;

public class controlador {

	public static void IniciarGame() {

		//Classe para controle total entre variáveis da Classe 'carregaBarra' e a Classe 'Compras'

		carregaBarra telaprin= new carregaBarra();
		// link da tela de jogo com a de upgrades que funciona
		Compras compras = new Compras(telaprin);
	
//		compras.setVisible(true);
//		telaprin.setVisible(true);
	
	}

}
