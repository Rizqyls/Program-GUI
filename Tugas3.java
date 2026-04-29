package modul4;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Panel;


public class Tugas3 extends Frame {
    public static void main(String [] args){
        Tugas3 flw = new Tugas3();
        Panel panelCenter = new Panel();

        flw.setTitle("GUI example");
        flw.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        flw.add(new Button("File"));
        flw.add(new Button("Help"));

        panelCenter.add(new Button("West"));
        panelCenter.add(new Button("Work space region"));

        flw.add(panelCenter, BorderLayout.CENTER);
        flw.setSize(100,100);
        flw.setVisible(true);
    }
}
