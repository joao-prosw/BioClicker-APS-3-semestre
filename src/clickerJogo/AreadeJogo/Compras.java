package clickerJogo.AreadeJogo;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

public class Compras extends JPanel {

	JButton fechar= new JButton ();
	JPanel linha1 = new JPanel();
	JPanel linha2 = new JPanel();
	JPanel linha3 = new JPanel();
	JPanel linha4 = new JPanel();
	JPanel linha5 = new JPanel();
	JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER));
	JLabel label= new JLabel();
	JLabel risco= new JLabel();
	JLabel risco2= new JLabel();
	JLabel risco3= new JLabel();
	JLabel risco4= new JLabel();
	JLabel risco5= new JLabel();
	JLabel x2=new JLabel();
	JLabel titulo1=new JLabel("coleta Organica");
	JLabel titulo2=new JLabel("Coleta  Plastico");
	JLabel titulo3=new JLabel("Coleta  Papel");
	JLabel titulo4=new JLabel("Coleta Vidro");
	JLabel titulo5=new JLabel("Coleta Metal");
	JLabel fe = new JLabel("X");
	JLabel[] bi = new JLabel[5];
	JLabel rapido= new JLabel();
	JLabel x4= new JLabel();
	JLabel auto= new JLabel();
	JLabel rapido2 = new JLabel();
	carregaBarra objeto;

	public Compras( carregaBarra prin) {
		objeto= prin;
		//configuraçoes basicas da pagina
		setSize(800, 600);
		setLayout(null);
		setBackground(getForeground());
		//botoes do menu, caminhos, e valores 
		botoesimagem(new JLabel[5],linha1,new String[]{"2x","velo","4x","auto","velo2"},1,10);
		botoesimagem(new JLabel[5],linha2,new String[]{"2x","velo","4x","auto","velo2"},2,100);
		botoesimagem(new JLabel[5],linha3,new String[]{"2x","velo","4x","auto","velo2"},3,1000);
		botoesimagem(new JLabel[5],linha4,new String[]{"2x","velo","4x","auto","velo2"},4,10000);
		botoesimagem(new JLabel[5],linha5,new String[]{"2x","velo","4x","auto","velo2"},5,100000);
		
		
		//plano de fundo
		posisionar_imagem(label,0,0,800,600,"res//tela_loja.png");
	
		
//botao sair com imagem		
		posisionar_imagem(fe,30,30,60,48,"res//xis.png");
		 fe.addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseEntered(MouseEvent e) {
	            	posisionar_imagem(fe,30,30,60,48,"res//xis.enter.png");
	            }

	            @Override
	            public void mouseClicked(MouseEvent e) {
	            	clickerJogo.Menu.TitleScreenTabePane.tabbedPane.setSelectedIndex(1);
	            }
	            @Override
	            public void mouseExited(MouseEvent e) {
	            	posisionar_imagem(fe,30,30,60,48,"res//xis.png");
	            }
	        });

		 
		//titulos 
		 Font font = new Font("MV Boli", Font.BOLD, 15);
		titulo1.setFont(font);
		titulo2.setFont(font);
		titulo3.setFont(font);
		titulo4.setFont(font);
		titulo5.setFont(font);
	
		 titulo1.setBounds(115,100,150,50);
		 titulo2.setBounds(115,155,150,50);
		 titulo3.setBounds(115,210,150,50);
		 titulo4.setBounds(115,265,150,50);
		 titulo5.setBounds(115,320,150,50);

	
	//adds
		painel.setOpaque(false);
		painel.add(linha1);
		painel.add(linha2);
		painel.add(linha3);
		painel.add(linha4);
		painel.add(linha5);
		painel.setBounds(100,130,700,300);
		posisionar_imagem(risco,120,295,600,6,"res//risco.png");
		posisionar_imagem(risco2,120,350,600,6,"res//risco.png");
		posisionar_imagem(risco3,120,240,600,6,"res//risco.png");
		posisionar_imagem(risco4,120,185,600,6,"res//risco.png");
		posisionar_imagem(risco5,120,130,600,6,"res//risco.png");
		posisionar_imagem(x2,230,90,60,41,"res//2x1.png");
		posisionar_imagem(rapido,330,90,50,41,"res//rapido.png");
		posisionar_imagem(x4,430,85,60,42,"res//x4.png");
		posisionar_imagem(auto,530,90,50,42,"res//auto1.png");
		posisionar_imagem(rapido2,630,90,50,42,"res//rapido2.png");
	
		add(titulo1);
		add(titulo2);
		add(titulo3);
		add(titulo4);
		add(titulo5);
		add(rapido);
		add(rapido2);
		add(risco);
		add(risco2);
		add(risco3);
		add(risco4);
		add(risco5);
		add(painel);
		add(auto);
//		add(fechar);
		add(fe);
		add(x2);
		add(x4);
		add(label);

		
	}
	
	public void botoesimagem(JLabel[] bot, JPanel pa,String[] fotos, int opcao, int valor) {
		//criador de botao so pra econimizar linha
		 for (int i = 0; i < 5; i++){
			 boolean  [] pode = new boolean[5];
			 pode[i]=true;
			 
			 pa.setOpaque(false);
			    bot[i] = new JLabel();
			    pa.setBackground(new Color(10,30,40));
			    pa.add(bot[i]);
			    bot[i].setPreferredSize(new java.awt.Dimension(90, 40));
			   int c=i;
			    posisionar_imagem(bot[i],0,0,90,40,"res//" + fotos[i]+".png");
			    BufferedImage sas =null;
			    BufferedImage s =null;
			    BufferedImage f =null;
				try {
					
					sas= ImageIO.read(new File("res//" + fotos[i]+"_ent.png"));	
					s= ImageIO.read(new File("res//" + fotos[i]+".png"));
					f= ImageIO.read(new File("res//boto_comprado.png"));
					
				} catch (IOException e) {
					
					e.printStackTrace();
				}
				
				Image sa = sas.getScaledInstance(bot[i].getWidth(), bot[i].getHeight(),Image.SCALE_SMOOTH);
				ImageIcon sa2= new ImageIcon(sa);
				sa = s.getScaledInstance(bot[i].getWidth(), bot[i].getHeight(),Image.SCALE_SMOOTH);
				ImageIcon sa3= new ImageIcon(sa);
				sa = f.getScaledInstance(bot[i].getWidth(), bot[i].getHeight(),Image.SCALE_SMOOTH);
				ImageIcon h= new ImageIcon(sa);
			    bot[i].addMouseListener(new MouseAdapter() {
		           
					@Override
		            public void mouseEntered(MouseEvent e) {
					
						
						if( pode[c]==true){
		            	bot[c].setIcon(sa2);
		            	}
		            }

		            @Override
		            public void mouseClicked(MouseEvent e) {
					if(pode[c] == true) {

						if(objeto.score>=valor*(c+1)) {
		            		bot[c].setIcon(h);
		            		pode[c]=false;
		            		objeto.score= objeto.score-valor*(c+1);
		            		objeto.Folrecorde.setText("" + objeto.score);
		            	switch(c)
		            	{
		            	case 0:
		            		objeto.aumento[opcao-1]= objeto.aumento[opcao-1]+1;
		            		
		            		break;
		            		
		            	case 1:
		            		objeto.tempo[opcao-1]= objeto.tempo[opcao-1]+30;
		            	
		            		break;
		            	case 2:
		            		objeto.aumento[opcao-1]= objeto.aumento[opcao-1]+1;
		            		
		            		break;
		            	case 3 :
		            		objeto.repetir[opcao-1]=true;
		            		break;
		            	case 4:
		            		objeto.tempo[opcao-1]= objeto.tempo[opcao-1]+30;
		            		break;
		            	}
		            	}
		            else {
		            	JOptionPane.showMessageDialog(null, "Você não tem "+(valor*(c+1))+ "  pontos!");
		            }

					}else{
						JOptionPane.showMessageDialog(null, "Você já comprou essa melhoria!");
					}
		            	
		            	
		            }
		            @Override
		            public void mouseExited(MouseEvent e) {
		            	if( pode[c]==true){
		            	bot[c].setIcon(sa3);
		            	}
		            }
		        });

		 }
			  
	}
	public void  posisionar_imagem(JLabel objeto, int x,int y,int largura, int altura, String caminho  )
	{//ele coloca imagem onde vc quiser usando JLabel
		BufferedImage ris =null;
		try {
			ris= ImageIO.read(new File(caminho));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		objeto.setBounds(x, y, largura, altura);
		objeto.setText("a");
		Image ri = ris.getScaledInstance(objeto.getWidth(), objeto.getHeight(),Image.SCALE_SMOOTH);
		ImageIcon ri2= new ImageIcon(ri);
		objeto.setIcon(ri2);
		
	}
	public void mudar(JLabel label, String caminho)
	{
		BufferedImage ris =null;
		try {
			ris= ImageIO.read(new File(caminho));
		} catch (IOException e) {
			
			e.printStackTrace();
		
	}
		Image ri = ris.getScaledInstance(label.getWidth(), label.getHeight(),Image.SCALE_SMOOTH);
		ImageIcon ri2= new ImageIcon(ri);
		label.setIcon(ri2);
	}
	}
	

	
