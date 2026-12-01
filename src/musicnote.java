 import javax.swing.ImageIcon;

public class musicnote extends Ranged {
    public musicnote(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\musiicnote.png"));
    }

    public musicnote(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}