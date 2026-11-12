import javax.swing.ImageIcon;

public class pizza extends Ranged {
    public pizza(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\pizzaa.png"));
    }

    public pizza(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}