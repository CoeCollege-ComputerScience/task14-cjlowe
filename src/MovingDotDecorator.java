import java.awt.*;

public class MovingDotDecorator extends MovingDot{
    private MovingDot md;

    public MovingDotDecorator(MovingDot md) {
        super();
        this.md = md;
    }

    public MovingDotDecorator() {
    }

    @Override
    public Point getCenter() {
        return md.getCenter();
    }

    @Override
    public void setCenter(double x, double y) {
        md.setCenter(x,y);
    }

    @Override
    public boolean isInside(Point p) {
        return md.isInside(p);
    }

    @Override
    public void setColor(Color color) {
        md.setColor(color);
    }

    @Override
    void paint(Graphics g) {
        md.paint(g);
    }
    
    @Override
    public double getDx() {
        return md.getDx();
    }

    @Override
    public double getDy() {
        return md.getDy();
    }

    @Override
    public void setDx(double dx) {
        md.setDx(dx);
    }

    @Override
    public void setDy(double dy) {
        md.setDy(dy);
    }

    @Override
    public void setSpeed(double speed) {
        md.setSpeed(speed);
    }

    @Override
    public void setDirection(Point direction) {
        md.setDirection(direction);
    }

    @Override
    public double getSpeed() {
        return md.getSpeed();
    }

    @Override
    public Point getDirection() {
        return md.getDirection();
    }

    @Override
    public void setMotion(double x, double y) {
        md.setMotion(x, y);
    }

    @Override
    public void move() {
        md.move();
    }

    @Override
    public double getAng() {
        return md.getAng();
    }

    @Override
    public void setAng(double ang) {
        md.setAng(ang);
    }

    @Override
    public int getTop() {
        return md.getTop();
    }

    @Override
    public int getBottom() {
        return md.getBottom();
    }

    @Override
    public int getLeft() {
        return md.getLeft();
    }

    @Override
    public boolean isRunning() {
        return md.isRunning();
    }

    @Override
    public void setRunning(boolean running) {
        md.setRunning(running);
    }

    @Override
    public int getRight() {
        return md.getRight();
    }



}
