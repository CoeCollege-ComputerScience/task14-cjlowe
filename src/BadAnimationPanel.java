import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

public class BadAnimationPanel extends JPanel {

    private Dot d;
    private ArrayList<Dot> dots;


    public BadAnimationPanel() {
        dots = new ArrayList<Dot>();
        setPreferredSize(new Dimension(500,500));
        setBackground(Color.WHITE);
        addMouseListener(new MousePlay());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Dot theDot: dots) {
            theDot.paint(g);
            Point p = theDot.getCenter();
            theDot.setCenter(p.x, p.y+5);
        }
//        try {
//            Thread.sleep(100);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        repaint();
    }

    private class MousePlay implements MouseListener, MouseMotionListener {

        @Override
        public void mouseClicked(MouseEvent e) {
            int newX = e.getX();
            int newY = e.getY();
            d = new Dot(new Point(newX, newY));
            dots.add(d);

            repaint();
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
