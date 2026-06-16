import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class janela {
    public static void main(String[] args){

        JFrame janela = new JFrame( "Eventos");

        JButton botao = new JButton("Clique Aqui");
        janela.add(botao);
        botao.addActionListener( new ActionListener() {
            @Override   
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                 janela,
                    "Você clicou no botão!"   
                );
            }
        });


        janela.setTitle( "Minha Primeira Janela");
        janela.setSize( 400, 400);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible( true);
    }

}
