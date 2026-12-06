import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class ShipPanel extends JPanel {
    int x;
    int y;
    Dot ship;

    public ShipPanel() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.WHITE);
        ship = new Dot(new Point(250, 250), 30);
        ship.setImg("Images/ship.png");
        MousePlay mp = new MousePlay();
        addMouseListener(mp);
        addMouseMotionListener(mp);
    }

    @Override
    protected synchronized void paintComponent(Graphics g) {
        super.paintComponent(g);
        ship.paint(g);
        repaint();
    }

    private class MousePlay implements MouseListener, MouseMotionListener {

        @Override
        public void mouseClicked(MouseEvent e) {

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
            ship.pointToward(e.getPoint());
            System.out.println(e.getPoint());
        }

        @Override
        public void mouseMoved(MouseEvent e) {

        }
    }
}
