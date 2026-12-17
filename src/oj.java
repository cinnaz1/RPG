import javax.swing.ImageIcon;

public class oj extends Ranged {
    public oj(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\oj.png"));
    }

    public oj(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}