import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moveable Ball");
        //JFrame frame2 = new JFrame("Drop Ball");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.getContentPane().add(new DrawingPanel());
        //frame2.getContentPane().add(new BadAnimationPanel());
        //frame.getContentPane().add(new MovingDotPanel());
        frame.getContentPane().add(new ShipPanel());

        frame.pack();
        frame.setVisible(true);
      //  frame2.pack();
       // frame2.setVisible(true);
    }
}