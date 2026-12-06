import java.util.Random;

public class MeanderDecorator extends MovingDotDecorator{
    MovingDot md;

    public MeanderDecorator(MovingDot md){
        super(md);
        this.md = md;
    }

    public void move() {
        Random rand = new Random();
        double ddx = rand.nextDouble(-0.2, 0.2);
        double ddy = rand.nextDouble(-0.2, 0.2);
        double dx = md.getDx() + ddx;
        double dy = md.getDy() + ddy;

        double speed = Math.sqrt(dx * dx + dy * dy);
        double originalSpeed = md.getSpeed();

        double finalDx = (dx / speed) * originalSpeed;
        double finalDy = (dy / speed) * originalSpeed;

        md.setMotion(finalDx, finalDy);
        md.move();
    }
}
