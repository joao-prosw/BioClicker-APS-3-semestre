package clickerJogo.Menu;

import javax.swing.JFrame;


public class TitleScreen{

    public JFrame Janela = new JFrame("BioClicker - Build 0.99a");

    public TitleScreen(){

        // Setando as configurações do JFrame (Tela que dá visão ao User)
        Janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Janela.setLocationRelativeTo(null);
        Janela.setResizable(false);
        Janela.setSize(800, 600);

        //Cria a separação de Telas
        Janela.add(new TitleScreenTabePane());

        Janela.setVisible(true);
    }
}
