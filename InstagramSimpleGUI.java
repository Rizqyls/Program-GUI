package modul4;

import javax.swing.*;
import java.awt.*;

public class InstagramSimpleGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Instagram Sederhana");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,600);
        frame.setLayout(new BorderLayout());

        // Header (atas)
        JLabel header = new JLabel("Instagram", JLabel.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        frame.add(header, BorderLayout.NORTH);

        // Feed (tengah)
        JPanel feedPanel = new JPanel();
        feedPanel.setLayout(new GridLayout(3,1,10,10)); // 3 postingan contoh

        // Postingan 1
        JPanel post1 = new JPanel(new BorderLayout());
        post1.add(new JLabel("📷 Foto 1", JLabel.CENTER), BorderLayout.CENTER);
        post1.add(new JLabel("Caption: Liburan di Bandung", JLabel.CENTER), BorderLayout.SOUTH);

        // Postingan 2
        JPanel post2 = new JPanel(new BorderLayout());
        post2.add(new JLabel("📷 Foto 2", JLabel.CENTER), BorderLayout.CENTER);
        post2.add(new JLabel("Caption: Ngopi sore", JLabel.CENTER), BorderLayout.SOUTH);

        // Postingan 3
        JPanel post3 = new JPanel(new BorderLayout());
        post3.add(new JLabel("📷 Foto 3", JLabel.CENTER), BorderLayout.CENTER);
        post3.add(new JLabel("Caption: Coding Java GUI", JLabel.CENTER), BorderLayout.SOUTH);

        feedPanel.add(post1);
        feedPanel.add(post2);
        feedPanel.add(post3);

        frame.add(feedPanel, BorderLayout.CENTER);

        // Navigation bar (bawah)
        JPanel navBar = new JPanel(new GridLayout(1,3));
        navBar.add(new JButton("Home"));
        navBar.add(new JButton("Search"));
        navBar.add(new JButton("Profile"));
        frame.add(navBar, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
