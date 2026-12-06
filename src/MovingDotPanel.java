import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MovingDotPanel extends JPanel {
    MovingDot d;

    public MovingDotPanel() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.WHITE);
        MousePlay mp = new MousePlay();
        addMouseListener(mp);
        addMouseMotionListener(mp);
    }

    @Override
    protected synchronized void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (d != null) {
            d.paint(g);
        }
        repaint();
    }

    private class MousePlay implements MouseListener, MouseMotionListener {

        @Override
        public void mouseClicked(MouseEvent e) {
            Point source = new Point(250,250);
            d = new MovingDot(source,e.getPoint(),1);

            // Try uncommenting the next two lines to see what happens
            d.setImg("Images/redbug.png");
            d = new GravityDotDecorator(d);
            d = new BoundedDotDecorator(d, new Point(500,500));


            Thread t = new Thread(d);
            t.start();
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
