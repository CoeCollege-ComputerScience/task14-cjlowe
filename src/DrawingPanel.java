import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

public class DrawingPanel extends JPanel {
    int x;
    int y;
    Dot currentDot;
    Dot draggedDot;

    private ArrayList<Dot> dotList;

    public DrawingPanel() {
        dotList = new ArrayList<Dot>();
        setPreferredSize(new Dimension(500,500));
        setBackground(Color.WHITE);
        x = 100;
        y = 100;
        addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                x = e.getX();
                y = e.getY();
                Point p = new Point(x, y);
                if (e.getButton() == e.BUTTON2) {
                    for (Dot dot : dotList) {
                        if (dot.isInside(p)) {
                            dotList.remove(dot);
                            repaint();
                            break;
                        }
                    }
                }
                currentDot= null;
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if(e.getButton()==e.BUTTON1 || !e.isMetaDown()) {
                    Point p = new Point(e.getX(), e.getY());
                    for (Dot dot:dotList){
                        if(dot.isInside(p)){
                            currentDot = dot;
                            dotList.remove(dot);
                            draggedDot = dot;
                            break;
                        }
                    }
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if(e.getButton()==e.BUTTON1 || !e.isMetaDown()){
                    if(draggedDot != null){
                        currentDot = draggedDot;
                        draggedDot = null;
                    }
                    Point p = new Point(e.getX(), e.getY());
                    Point dest = new Point();
                    currentDot = new Dot(p);
                    dotList.add(currentDot);
                    //currentDot = null;

                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });

        addMouseMotionListener(new MouseMotionListener() {
            @Override
            public void mouseDragged(MouseEvent e) {
                Point p = new Point(e.getX(),e.getY());
                currentDot = new Dot(p);

            }

            @Override
            public void mouseMoved(MouseEvent e) {

            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (currentDot != null) {
            currentDot.setColor(Color.RED);
            currentDot.paint(g);
        }

        for (Dot d: dotList){
            d.setColor(Color.BLUE);
            d.paint(g);
        }
       repaint();

    }
}
