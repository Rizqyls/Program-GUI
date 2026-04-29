package modul4;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Panel;

public class GraphicPanel extends Panel {
    public GraphicPanel () {
        setBackground (Color.black) ;
    }

    public void paint (Graphics g) {
        g.setColor (new Color (0,255,0) ) ; //green
        g.setFont (new Font ("Helvetica", Font.PLAIN, 16) ) ;
        g.drawString ("Hello GUI World!", 30, 100) ;
        g.setColor (new Color (1.0f, 0,0)); //red
        g.fillRect (30, 100, 150, 10);

        g.setColor(Color.blue);
        g.setFont(new Font("Serif", Font.BOLD, 16));
        g.drawString("Pemrograman Objek 2", 30, 60);

        g.setColor(Color.yellow);
        g.setFont(new Font("SansSerif", Font.PLAIN, 16));
        g.drawString("Modul 4 GUI", 30, 140);
    }

    public static void main (String args []) {
        Frame f = new Frame ("Testing Graphics Panel") ;
        GraphicPanel gp = new GraphicPanel () ;
        f.add (gp);
        f.setSize (600, 300) ;
        f.setVisible (true) ;
    }
}
