package clickerJogo.AreadeJogo;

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

import clickerJogo.Menu.TitleScreenTabePane;

public class TelaFinal extends JPanel{

    GameGoBack gobackHandler = new GameGoBack();
    GameExitHandler exitHandler = new GameExitHandler();


	public TelaFinal() {
		super.setSize(800,600);
	    super.setLayout(null);

        ImageIcon SairIcon = new ImageIcon("res//Sair_Jogo.png");
        ImageIcon VoltarIcon = new ImageIcon("res//Voltar_Jogo.png");

        BufferedImage img = null;

        try {
            img = ImageIO.read(new File("res//Tela_Final.png"));
        } catch( IOException e) {
            e.printStackTrace();
        }

        Image dimg = img.getScaledInstance(800, 570, Image.SCALE_SMOOTH);

        ImageIcon imageIcon = new ImageIcon(dimg);
		JLabel icone = new JLabel();

        icone.setIcon(imageIcon);
        icone.setBounds(-10,-15, 800, 600);

        JButton Sair = new JButton();
        JButton Voltar = new JButton();

        Voltar.setBounds(40, 250, 230, 60);
        Voltar.setOpaque(false);
		Voltar.setContentAreaFilled(false);
		Voltar.setBorderPainted(false);
        Voltar.addActionListener(gobackHandler);
        Voltar.setIcon(VoltarIcon);

        Sair.setBounds(520, 250, 230, 60);
        Sair.setOpaque(false);
		Sair.setContentAreaFilled(false);
		Sair.setBorderPainted(false);
        Sair.addActionListener(exitHandler);
        Sair.setIcon(SairIcon);

        super.add(Voltar);
        super.add(Sair);
        super.add(icone);

        setVisible(true);
	}

    public class GameGoBack implements ActionListener{
        
        public void actionPerformed(ActionEvent event){
            TitleScreenTabePane.tabbedPane.setSelectedIndex(1);
        }
    }

    public class GameExitHandler implements ActionListener{

        public void actionPerformed(ActionEvent event){
            System.exit(0);
        }
    }

}
