import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.Random;

public class MovingDotPanel extends JPanel {
    MovingDot d;
    ArrayList<MovingDot> dots = new ArrayList<>();

    public MovingDotPanel() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.WHITE);
        MousePlay mp = new MousePlay();
        addMouseListener(mp);
        addMouseMotionListener(mp);
        Timer timer = new Timer(16, e -> repaint());
        timer.start();
    }

    @Override
    protected synchronized void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        if (d != null) {
//            d.paint(g);
//        }
//        repaint();
        super.paintComponent(g);

        for (MovingDot d : dots) {
            d.paint(g);
        }
    }

    private class MousePlay implements MouseListener, MouseMotionListener {

        @Override
        public void mouseClicked(MouseEvent e) {
            MovingDot newDot = generateBug(randomColor(), e.getPoint());

            dots.add(newDot);
//            generateBug("red", e.getPoint());
//            Point source = new Point(250,250);
//            d = new MovingDot(source,e.getPoint(),1);

            // Try uncommenting the next two lines to see what happens
//            d.setImg("Images/redbug.png");
//            d = new GravityDotDecorator(d); //will likely turn off later
//            d = new BoundedDotDecorator(d, new Point(500,500));
//            d = new BugDecorator(d); //soon to be implemented


            Thread t = new Thread(newDot);
            t.start();
        }

        public String randomColor(){
            Random rand = new Random();
            int selected = rand.nextInt(4);

            if (selected == 0){
                return "blue";
            }
            else if (selected == 1){
                return "green";
            }
            else if (selected == 2){
                return "red";
            }
            else{
                return "yellow";
            }
        }


        public MovingDot generateBug(String color, Point spawn){
            Point sourceBug = new Point(250,250);
            MovingDot bug = new MovingDot(sourceBug, spawn, 1);
            bug.setImg("Images/" + color + "bug.png");
            bug = new BoundedDotDecorator(bug, new Point(500,500));
            bug = new MeanderDecorator(bug);
            return bug;

        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }

        @Override
        public void mouseDragged(MouseEvent e) {
        }

        @Override
        public void mouseMoved(MouseEvent e) {

        }
    }
}
