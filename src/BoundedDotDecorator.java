import java.awt.*;

public class BoundedDotDecorator extends MovingDotDecorator{
    private Point topLeft;
    private Point bottomRight;
    private MovingDot md;


    public BoundedDotDecorator(MovingDot md, Point BottomRight) {
        this (md, new Point(0,0), BottomRight);
    }

    public BoundedDotDecorator(MovingDot md, Point topLeft, Point bottomRight){
        super(md);
        this.bottomRight = bottomRight;
        this.topLeft = topLeft;
        this.md = md;
    }

    @Override
    public void move() {
        if (getTop() <= topLeft.y) {
            md.setMotion(md.getDx(), -md.getDy());
        }
        if (getBottom() >= bottomRight.y) {
            md.setMotion(md.getDx(), -md.getDy());
        }
        if (getLeft() <= topLeft.x) {
            md.setMotion(-md.getDx(), md.getDy());
        }
        if (getRight() >= bottomRight.x) {
            md.setMotion(-md.getDx(), md.getDy());
        }
        md.move();
    }
}
