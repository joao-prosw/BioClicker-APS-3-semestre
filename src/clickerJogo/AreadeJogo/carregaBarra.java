package clickerJogo.AreadeJogo;

import java.applet.Applet;
import java.applet.AudioClip;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import clickerJogo.Menu.TitleScreenTabePane;

//Barra de Carregamento do programa
@SuppressWarnings("removal")
public class carregaBarra extends JPanel implements ActionListener{
	public static String estadoJogo = "";//ARMAZENA JOGO SALVO
	//BOTÃO MUSICA
	JButton Tocar = new JButton("Tocar Musica");
	//
	//PARA UPGRADE
	static int[] aumento= {1,1,1,1,1};
	static int []tempo= {0,0,0,0,0};
	static boolean[] repetir= {false, false, false,false, false};
	//
	//IMAGEM DE FUNDO
	JLabel labelFundo = new JLabel();
	//

	//BOTÃO TELA FINAL E VOLTAR
	JButton botaoFinal = new JButton("Tela final");
	JButton botaoVoltar = new JButton("Tela Voltar");
	//
	//BARRAS
	JProgressBar barra = new JProgressBar();
	JProgressBar barra2 = new JProgressBar();
	JProgressBar barra3 = new JProgressBar();
	JProgressBar barra4 = new JProgressBar();
	JProgressBar barra5 = new JProgressBar();
	//
	//BOTÕES
	JButton botao1 = new JButton("");
	JButton botao2 = new JButton("");
	JButton botao3 = new JButton("");
	JButton botao4 = new JButton("");
	JButton botao5 = new JButton("");
	JButton Upgrade = new JButton("");
	//SALVAMENTO
	JButton Salvar = new JButton("");
	//
	//PONTOS FOLHA e LIXO RECORDE
	ImageIcon imagemFolha = new ImageIcon("res//Prancheta_10.75x.png");
	JLabel Folrecorde = new JLabel (imagemFolha);
	static int score = 0;
		
	ImageIcon imagemLixo = new ImageIcon("res//Coletor_Lixo.png");
	JLabel LIrecorde = new JLabel (imagemLixo);
	int LIscore = 0;
	//
	//IMAGEM ARVORE
	ImageIcon arvoreFundo = new ImageIcon("res//Arvore3.png");
	JLabel arvore = new JLabel (arvoreFundo);
	//
	//IMAGENS DE BOTÕES LIXO, UPGRADE E SALVAR
	ImageIcon lixo1 = new ImageIcon("res//Lixo_Maca.png");
	ImageIcon lixo2 = new ImageIcon("res//PET.png");
	ImageIcon lixo3 = new ImageIcon("res//Lixo_Papel.png");
	ImageIcon lixo4 = new ImageIcon("res//Lixo_Vidro.png");
	ImageIcon lixo5 = new ImageIcon("res//Lixo_Metal.png");
	ImageIcon up = new ImageIcon("res//Upgrade1x.png");
	ImageIcon sal = new ImageIcon("res//Salvar2.png");
	ImageIcon Final = new ImageIcon("res//Reciclagem_total.png");
	ImageIcon musica = new ImageIcon("res//MUSIC.png");
	//
	
	public carregaBarra() {
		
		confJanela(labelFundo, 0, 0, 800, 600, "res//tela_loja.png");
		
		//AÇÃO BOTÃO1
		botao1.addActionListener(new ActionListener() {
            private boolean clicado = false; 
			@Override
            public void actionPerformed(ActionEvent e) {
            	if (!clicado) {
            		new Temporizador().start();
            		botao1.setEnabled(false);
            	}	
            }
        });
		//
		//AÇÃO BOTÃO2
		botao2.addActionListener(new ActionListener() {
			@Override
		    public void actionPerformed(ActionEvent e) {  
				if (score >= 250) {
					new Temporizador2().start();
            		botao2.setEnabled(false);
				}
				else {
            		JOptionPane.showMessageDialog(null, "Você não tem 250 pontos!");
            	}
		    }
		});
		//
		//AÇÃO BOTÃO3
		botao3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {  
				if (score >= 750) {
		            new Temporizador3().start();
		            botao3.setEnabled(false);
		        }
				else {
					JOptionPane.showMessageDialog(null, "Você não tem 750 pontos!");
				}
			}
		});
		//
		//AÇÃO BOTÃO4
		botao4.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {  
				if (score >= 1500) {
				    new Temporizador4().start();
				    botao4.setEnabled(false);
				}else {
					JOptionPane.showMessageDialog(null, "Você não tem 1500 pontos!");
				}
			}
		});
		//
		//AÇÃO BOTÃO5
		botao5.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {  
				if (score >= 3000) {
					new Temporizador5().start();
				    botao5.setEnabled(false);
				}else{
					JOptionPane.showMessageDialog(null, "Você não tem 3000 pontos!");
				}
			}
		});
		//
		
		//AÇÃO PARA IR À TELA FINAL
		botaoFinal.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {  
				if(LIscore >= 3000){
					TitleScreenTabePane.tabbedPane.setSelectedIndex(3);
				}else{
					JOptionPane.showMessageDialog(null, "Você não tem 3000 lixos coletados!");
				}
			}
		});
		//
		//AÇÃO PARA TOCAR MUSICA

		Tocar.addActionListener(new ActionListener() {
			private boolean clicado = false;
			@Override
			public void actionPerformed(ActionEvent e) {
				if (!clicado) {
					clicado = (true);
					Tocar.setText("Parar");
					play("Definitivo");
				}	else {
					clicado = (false);
					stop("Definitivo");
					Tocar.setText("Tocar Musica");
				}	
			}
		});
		//
		//TELA upgrade
		Upgrade.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {  
				clickerJogo.Menu.TitleScreenTabePane.tabbedPane.setSelectedIndex(2);
			}
		});
		//
		
		//BOTÃO1
		botao1.setBounds(40, 216, 160, 70);
		botao1.setOpaque(false);
		botao1.setContentAreaFilled(false);
		botao1.setBorderPainted(false);
		botao1.setIcon(lixo1);
		add(botao1);
		//
		//BOTÃO2
		botao2.setBounds(40, 286, 160, 70);
		botao2.setOpaque(false);
		botao2.setContentAreaFilled(false);
		botao2.setBorderPainted(false);
		botao2.setIcon(lixo2);
		add(botao2);
		//
		//BOTÃO3
		botao3.setBounds(40, 356, 160, 70);
		botao3.setOpaque(false);
		botao3.setContentAreaFilled(false);
		botao3.setBorderPainted(false);
		botao3.setIcon(lixo3);
		add(botao3);
		//
		//BOTÃO4
		botao4.setBounds(40, 426, 160, 70);
		botao4.setOpaque(false);
		botao4.setContentAreaFilled(false);
		botao4.setBorderPainted(false);
		botao4.setIcon(lixo4);
		add(botao4);
		//
		//BOTÃO5
		botao5.setBounds(40, 496, 160, 70);
		botao5.setOpaque(false);
		botao5.setContentAreaFilled(false);
		botao5.setBorderPainted(false);
		botao5.setIcon(lixo5);
		add(botao5);
		//
		//BOTÃO UPGRADE
		Upgrade.setBounds(550, 50, 200, 80);
		Upgrade.setOpaque(false);
		Upgrade.setContentAreaFilled(false);
		Upgrade.setBorderPainted(false);
		Upgrade.setIcon(up);
		add(Upgrade);
		//
		//BOTÃO SALVAR - IDEIA PARA DEPOIS?
		//Salvar.setBounds(360, 45, 200, 80);
		//Salvar.setOpaque(false);
		//Salvar.setContentAreaFilled(false);
		//Salvar.setBorderPainted(false);
		//Salvar.setIcon(sal);
		//add(Salvar);
		//
		//BOTÃO DA TELA FINAL
		botaoFinal.setBounds(540, 356, 230, 70);
		botaoFinal.setOpaque(false);
		botaoFinal.setContentAreaFilled(false);
		botaoFinal.setBorderPainted(false);
		botaoFinal.setIcon(Final);
		botaoFinal.setIcon(Final);
		add(botaoFinal);
		//
		//BOTÃO PARA TOCAR MUSICA - IDEIA PARA DEPOIS?
		//Tocar.setBounds(540, 200, 230, 70);
		//add(Tocar);
		//
		//BARRA1
		barra.setBounds(200, 220, 300, 50);
		barra.setBorderPainted(false);
		barra.setStringPainted(true);
		barra.setValue(0);
		barra.setFont(new Font("Jokerman",Font.BOLD,20));
		barra.setMaximum(100);
		barra.setBackground(new Color(70,40,20));
		barra.setForeground(new Color(50,150,80));
		add(barra);
		//
		//BARRA2
		barra2.setBounds(200, 290, 300, 50);
		barra2.setBorderPainted(false);
		barra2.setStringPainted(true);
		barra2.setValue(0);
		barra2.setFont(new Font("Jokerman",Font.BOLD,20));
		barra2.setMaximum(100);
		barra2.setBackground(new Color(210,30,30));
		barra2.setForeground(new Color(50,150,80));
		add(barra2);
		//
		//BARRA3
		barra3.setBounds(200, 360, 300, 50);
		barra3.setBorderPainted(false);
		barra3.setStringPainted(true);
		barra3.setValue(0);
		barra3.setFont(new Font("Jokerman",Font.BOLD,20));
		barra3.setMaximum(100);
		barra3.setBackground(new Color(40,40,140));
		barra3.setForeground(new Color(50,150,80));
		add(barra3);
		//
		//BARRA4
		barra4.setBounds(200, 430, 300, 50);
		barra4.setBorderPainted(false);
		barra4.setStringPainted(true);
		barra4.setValue(0);
		barra4.setFont(new Font("Jokerman",Font.BOLD,20));
		barra4.setMaximum(100);
		barra4.setBackground(new Color(10,110,10));
		barra4.setForeground(new Color(50,150,80));
		add(barra4);
		//
		//BARRA5
		barra5.setBounds(200, 500, 300, 50);
		barra5.setBorderPainted(false);
		barra5.setStringPainted(true);
		barra5.setValue(0);
		barra5.setFont(new Font("Jokerman",Font.BOLD,20));
		barra5.setMaximum(100);
		barra5.setBackground(new Color(255,190,0));
		barra5.setForeground(new Color(50,150,80));
		add(barra5);
		//
		
		//PONTOS DE COLETA
		Folrecorde.setBounds(140, 40, 300, 50);
		Folrecorde.setFont(new Font("Jokerman",Font.BOLD,30));
		Folrecorde.setText("" + score);
		add(Folrecorde);
		
		LIrecorde.setBounds(130, 100, 300, 50);
		LIrecorde.setFont(new Font("MV Boli",Font.BOLD,30));
		LIrecorde.setText("" + LIscore);
		add(LIrecorde);
		//
		//ARVORE
		arvore.setBounds(40, 40, 170, 160);
		add(arvore);
		//
		
		//IMAGEM DE FUNDO
		add (labelFundo);
		//
	
	}
    //
	//MUSICA
	@SuppressWarnings("deprecation")
	private void play (String Audio) {
		URL url = carregaBarra.class.getResource(Audio + ".wav");
		AudioClip audio = Applet.newAudioClip(url);
		audio.loop();
	}
	//
	@SuppressWarnings("deprecation")
	private void stop (String Audio){
		URL url = carregaBarra.class.getResource(Audio + ".wav");
		AudioClip audio = Applet.newAudioClip(url);
		audio.stop();
	}
	
	//Carregador das BARRAS
	public class Temporizador extends Thread {
	//PONTOS DE COLETA	
	
	private static final int Coleta = 10;
	private static final int Lixo = 10;
    //
	//BARRA1	
		public void run() {
			//enquanto o metodo getValue da barra for menor que 100
			do {
			while(barra.getValue()<100) {
				try {
					sleep(90-tempo[0]);
					barra.setValue(barra.getValue() + 1 );
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			barra.setValue(0);
            barra.repaint();
            if (repetir[0]==false){
            botao1.setEnabled(true);
            }
            
            //ENTREGA DE PONTOS
        	score += Coleta*aumento[0];
       
        	Folrecorde.setText("" + score);
        	LIscore += Lixo;
        	LIrecorde.setText("" + LIscore);
        	//
			}while(repetir[0]==true);
		}
	//
	}
	//BARRA2
	public class Temporizador2 extends Thread{
		//PONTOS DE COLETA
		private static final int Coleta = 100;
		private static final int Lixo = 10;
        //
		public void run() {
			//enquanto o metodo getValue da barra for menor que 100
			do {
			while(barra2.getValue()<100) {
				try {
					sleep(150-tempo[1]);
					barra2.setValue(barra2.getValue() + 1 );
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			barra2.setValue(0);
            barra2.repaint();
            if(repetir[1]==false) {
            botao2.setEnabled(true);
            }
            //ENTREGA DE PONTOS
        	score += Coleta*aumento[1];
       
        	Folrecorde.setText("" + score);
        	LIscore += Lixo;
        	LIrecorde.setText("" + LIscore);
			}while(repetir[1]==true);	//
		}
	//	
	}
	//BARRA3
	public class Temporizador3 extends Thread{
		//PONTOS DE COLETA
		private static final int Coleta = 800;
		private static final int Lixo = 20;
        //
		public void run() {
			do {
			//enquanto o metodo getValue da barra for menor que 100
			while(barra3.getValue()<100) {
				try {
					sleep(200-tempo[2]);
					barra3.setValue(barra3.getValue() + 1 );
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			barra3.setValue(0);
	        barra3.repaint();
	        if(repetir[2]==false){
	        botao3.setEnabled(true);
	        }
	        //ENTREGA DE PONTOS
        	score += Coleta*aumento[2];
        	
        	Folrecorde.setText("" + score);
        	LIscore += Lixo;
        	LIrecorde.setText("" + LIscore);
			}while(repetir[2]==true);	
		}
	//	
	}
//BARRA4
public class Temporizador4 extends Thread{
//PONTOS DE COLETA
private static final int Coleta = 500;
private static final int Lixo = 30;
        //
public void run() {
	do {
	//enquanto o metodo getValue da barra for menor que 100
	while(barra4.getValue()<100) {
		try {
			sleep(300-tempo[3]);
			barra4.setValue(barra4.getValue() + 1 );
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	barra4.setValue(0);
	barra4.repaint();
	if(repetir[3]==false){
	botao4.setEnabled(true);
	}
	   //ENTREGA DE PONTOS
       score += Coleta*aumento[3];
        
       Folrecorde.setText("" + score);
       LIscore += Lixo;
       LIrecorde.setText("" + LIscore);
	}while(repetir[3]==true);
     //
}
//	
}
//BARRA5
public class Temporizador5 extends Thread{
//PONTOS DE COLETA
private static final int Coleta = 1000;
private static final int Lixo = 40;
      //
	public void run() {
	 do {
	//enquanto o metodo getValue da barra for menor que 100
	while(barra5.getValue()<100) {
		try {
			sleep(360-tempo[4]);
			barra5.setValue(barra5.getValue() + 1 );
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	barra5.setValue(0);
	barra5.repaint();
	if(repetir[4]==false) {
	botao5.setEnabled(true);
	}
			
		//ENTREGA DE PONTOS
       score += Coleta*aumento[4];
     
       Folrecorde.setText("" + score);
       LIscore += Lixo;
       LIrecorde.setText("" + LIscore);
		}while(repetir[4]==true);
       //
	}	
//
}
	
	//Janela
    public void confJanela(JLabel labelFundo, int x,int y,int largura, int altura, String caminho) {
    	setSize(800,600);
    	setLayout(null);
    	setVisible(true);
    	
    	//IMAGEM DE FUNDO
    	BufferedImage riss =null;
		try {
			riss= ImageIO.read(new File(caminho));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		labelFundo.setBounds(x, y, largura, altura);
		labelFundo.setText("a");
		Image rii = riss.getScaledInstance(labelFundo.getWidth(), labelFundo.getHeight(),Image.SCALE_SMOOTH);
		ImageIcon ri22 = new ImageIcon(rii);
		labelFundo.setIcon(ri22);
		//
    }
    
	@Override
	public void actionPerformed(ActionEvent e) {
		
	}
}
