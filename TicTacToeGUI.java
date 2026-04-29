package modul4;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TicTacToeGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Tic-Tac-Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 350); 

        JPanel panelNorth = new JPanel(new BorderLayout());
        JLabel fileLabel = new JLabel("File", JLabel.LEFT);
        panelNorth.add(fileLabel, BorderLayout.WEST);

        JPanel panelSouth = new JPanel(new GridLayout(2,1));
        panelSouth.add(new JLabel("Player Ones' Turn", JLabel.CENTER));

        JPanel panelCenter = new JPanel(new GridLayout(3,3));
        for(int i=0; i<9; i++) {
            panelCenter.add(new JButton(""));
        }

        frame.add(panelNorth, BorderLayout.NORTH);
        frame.add(panelCenter, BorderLayout.CENTER);
        frame.add(panelSouth, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
