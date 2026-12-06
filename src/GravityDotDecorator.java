import java.awt.*;

public class GravityDotDecorator extends MovingDotDecorator{

    private Point topLeft;
    private Point bottomRight;
    private MovingDot md;

    public GravityDotDecorator(MovingDot md) {
        super(md);
        this.md = md;
    }

    @Override
    public void move() {
        md.setMotion(md.getDx(), md.getDy()+.008);
        md.move();
    }
}
