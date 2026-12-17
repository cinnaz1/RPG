import javax.swing.ImageIcon;

public class spiderwebb extends Ranged {
    public spiderwebb(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\spiderwebb.jpg"));
    }

    public spiderwebb(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}