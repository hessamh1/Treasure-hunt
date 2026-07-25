import java.util.Date;
import java.util.Random;

public class Spin extends Entity {
    int x;
    int y;

    Random random = new Random(new Date().getTime());

    public Spin(int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

    public void reSpin(Object[][] Gametiles) {

        while (true) {
            int randomx = random.nextInt(0, 10);
            int randomy = random.nextInt(0, 10);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = new Spin(randomx, randomy, "SPN", false);
                Gametiles[x][y] = null;
                this.x = randomx;
                this.y = randomy;
                break;
            }
        }

    }

}
