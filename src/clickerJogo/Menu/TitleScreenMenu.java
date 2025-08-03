package clickerJogo.Menu;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class TitleScreenMenu{

	public JPanel painel = new JPanel();
	GameStartHandler startHandler = new GameStartHandler();
	GameExitHandler exitHandler = new GameExitHandler();
	final static Font _Titulofonte = new Font("Jokerman", Font.BOLD, 32);
	final static Font _Tituloresto = new Font("Jokerman", Font.ITALIC, 20);

	public TitleScreenMenu(){
		criarTeladeJogo();
	}

	public void criarTeladeJogo(){
		//Aplicando resolução absoluta para todos os objetos do jogo
		painel.setLayout(null);

		//Método para criação de imagem de fundo
		BufferedImage img = null;

        try {
            img = ImageIO.read(new File("res//tela_loja.png"));
        } catch( IOException e) {
            e.printStackTrace();
        }

        Image dimg = img.getScaledInstance(800, 570, Image.SCALE_SMOOTH);

        ImageIcon imageIcon = new ImageIcon(dimg);
		JLabel icone = new JLabel();
		icone.setBounds(-10,-15, 800, 600);

        icone.setIcon(imageIcon);

		//Criação do Titulo do jogo
		JLabel lblTitle = new JLabel("BioClicker");		
		lblTitle.setForeground(Color.white);
		lblTitle.setFont(_Titulofonte);
		lblTitle.setBounds(50, 75, 200, 40);

		//Botoes para Iniciar um novo jogo, Carregar um Save feito ou sair do jogo

		JButton btnIniciar = new JButton("Novo Jogo");
		btnIniciar.setBackground(Color.black);
		btnIniciar.setForeground(Color.white);
		btnIniciar.setFocusPainted(false);
		btnIniciar.setBorderPainted(false);
		btnIniciar.setHorizontalAlignment(SwingConstants.LEFT);
		btnIniciar.setOpaque(false);
		btnIniciar.addActionListener(startHandler);
		btnIniciar.setFont(_Tituloresto);
		btnIniciar.setBounds(50, 275, 200, 40);

		JButton btnSair = new JButton("Sair");
		btnSair.setBackground(Color.black);
		btnSair.setForeground(Color.white);
		btnSair.setFocusPainted(false);
		btnSair.setBorderPainted(false);
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setOpaque(false);
		btnSair.addActionListener(exitHandler);
		btnSair.setFont(_Tituloresto);
		btnSair.setBounds(50, 345, 200, 40);

		//Torna todos os objetos visíveis.
		painel.add(lblTitle);
		painel.add(btnIniciar);
		painel.add(btnSair);
		painel.add(icone);

		painel.setVisible(true);
	}

	public void RodarJogo(){
		TitleScreenTabePane.tabbedPane.setSelectedIndex(1);
	}

	//Sai do jogo por completo
	public void sairdoJogo(){
		System.exit(0);
	}

	//ActionListener para o Botão 'Novo Jogo' para ir para a tela de jogo
	public class GameStartHandler implements ActionListener{

		public void actionPerformed(ActionEvent event){
			RodarJogo();
		}
	}

	//ActionLister para o Botão 'Sair' para sair do jogo
	public class GameExitHandler implements ActionListener {

		public void actionPerformed(ActionEvent event){

			sairdoJogo();
		}
	}

}
