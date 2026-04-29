package modul4;

import java.awt.Color;
import java.awt.Frame;
import java.awt.Panel;

public class FrameWithPanel {
    private Frame f;

    public FrameWithPanel (String title) {
        f = new Frame (title) ;
    }
    public void launchFrame () {
        f.setSize (200,200);
        f.setBackground (Color.blue) ;
        f.setLayout (null) ; 

        //objek 1
        Panel pan1 = new Panel () ;
        pan1.setSize (100,100) ;
        pan1.setBackground (Color.red) ;
        f.add (pan1) ;
        f.setVisible (true) ;

        //objek 2
        Panel pan2= new Panel () ;
        pan2.setSize (100,100) ;
        pan2.setLocation(0,100);
        pan2.setBackground (Color.yellow) ;
        f.add (pan2) ;
        f.setVisible (true) ;

        //objek 3
        Panel pan3= new Panel () ;
        pan3.setSize (100,100) ;
        pan3.setLocation(100,0);
        pan3.setBackground (Color.green) ;
        f.add (pan3) ;

        //objek 4
        Panel pan4= new Panel () ;
        pan4.setSize (100,100) ;
        pan4.setLocation(100,100);
        pan4.setBackground (Color.white) ;
        f.add (pan4) ;
        f.setVisible (true) ;

    }
    public static void main (String args []) {
        FrameWithPanel guiWindow = new FrameWithPanel ("Frame with Panel") ;
        guiWindow.launchFrame () ;
    }
}
