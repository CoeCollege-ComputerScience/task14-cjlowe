import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class Dot {
    protected int radius;
    protected double x;
    protected double y;
    protected double ang;
    protected Color color;
    private ImageIcon icon;
    private Image img;

    public Dot(){
        this.x = 0;
        this.y=0;
        radius = 25;
        color = Color.BLACK;
        ang = 0;
    }

    public Dot(Point center) {
        this.x = center.x;
        this.y = center.y;
        radius = 25;
        color = Color.BLUE;
    }

    public Dot(Point center, int radius) {
        this.x = center.x;
        this.y = center.y;
        this.radius = radius;
        color = Color.BLUE;
    }

    public void setImg(String fname) {
        icon = new ImageIcon(fname);
        img = icon.getImage().getScaledInstance(radius*2,radius*2,Image.SCALE_DEFAULT);
    }

    public Point getCenter() {
        return new Point((int)x, (int)y);
    }

    public void setCenter(double x, double y){
        this.x = x;
        this.y = y;
    }

    public int getTop(){
        return (int) y -radius;
    }
    public int getBottom(){
        return (int) y + radius;
    }
    public int getLeft(){
        return (int) x - radius;
    }
    public int getRight(){
        return (int) x +radius;
    }


    public Rectangle getRegion(){
        return  new Rectangle(getTop(),getLeft(), 2*radius, 2 *radius);
    }

    void paint(Graphics g) {
        if (img == null) {
            Color old = g.getColor();
            g.setColor(color);
            g.fillOval(getLeft(), getTop(), radius * 2, radius * 2);
            g.setColor(old);
        }
        else {
            Graphics2D gr = (Graphics2D) g;
            int cx = img.getWidth(null) / 2;
            int cy = img.getHeight(null) / 2;
            AffineTransform oldAT = gr.getTransform();
            gr.translate((int) x, (int) y);
            gr.rotate(ang);
            gr.translate(-cx , -cy);
            gr.drawImage(img, 0, 0, null);
            gr.setTransform(oldAT);
        }
    }

    public boolean isInside(Point p){
        Point center = new Point((int)x,(int)y);
        return p.distance(center)<radius;
    }

    public void setColor(Color c){
        this.color = c;
    }

    public double getAng() {
        return ang;
    }


    public void pointToward (Point direction) {
        double nextX = direction.getX() - this.getCenter().x;
        double nextY = direction.getY() - this.getCenter().y;
        setAng(Math.atan2(nextY, nextX));
        System.out.println(direction);
    }

    public void setAng(double ang) {
        this.ang = ang;
    }
}