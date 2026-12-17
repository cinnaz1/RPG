import javax.swing.ImageIcon;

public class crow extends Ranged {
    public crow(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\crow.jpg"));
    }

    public crow(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}