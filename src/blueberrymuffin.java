import javax.swing.ImageIcon;

public class blueberrymuffin extends Ranged {
    public blueberrymuffin(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\bluebeb.jpg"));
    }

    public blueberrymuffin(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}