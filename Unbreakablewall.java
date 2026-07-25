import java.util.Date;
import java.util.Random;

public class Unbreakablewall extends Entity{
    int x;
    int y;
    Random random = new Random(new Date().getTime());
    public Unbreakablewall(int x, int y,String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }
}
