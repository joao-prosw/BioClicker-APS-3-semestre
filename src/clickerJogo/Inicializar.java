package clickerJogo;

import clickerJogo.Menu.TitleScreen;

public class Inicializar{

	public static void main(String []args) {
		//Inicia o Jogo por completo
		//AVISO!!! Capaz de demorar para carregar por conta da quantidade de assets,
		//e quantidade de objetos existentes nas classes criadas.
		//Favor esperar ao redor de 30 a 60 segundos.
		new TitleScreen();
	}
}
