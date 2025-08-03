package clickerJogo.Menu;

import java.awt.Dimension;

import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import clickerJogo.AreadeJogo.Compras;
import clickerJogo.AreadeJogo.TelaFinal;
import clickerJogo.AreadeJogo.carregaBarra;

public class TitleScreenTabePane extends JPanel{

    public static JTabbedPane tabbedPane = new JTabbedPane();

    public TitleScreenTabePane(){

        //Método para resolução absoluta dentro da superclasse JPanel
        super.setLayout(null);
        
        tabbedPane.setLocation(-1, -25);
        tabbedPane.setSize(800, 600);

        //Instância da Classe 'TitleScreenMenu'
        JComponent panel1 = new TitleScreenMenu().painel;
        panel1.setPreferredSize(new Dimension(800, 600));
        tabbedPane.addTab("Tab 1", null, panel1);
        
        JComponent panel2 = new carregaBarra();
        tabbedPane.addTab("Tab 2", null, panel2);
        carregaBarra barra = new carregaBarra();

        JComponent panel3 = new Compras(barra);
        tabbedPane.addTab("Tab 3", null, panel3);

        JComponent panel4 = new TelaFinal();
        tabbedPane.addTab("Tabela", null, panel4);
        
        add(tabbedPane);
        
        tabbedPane.setTabLayoutPolicy(JTabbedPane.WRAP_TAB_LAYOUT);
    }
    

    
}
