import javax.swing.ImageIcon;

public class Bow extends Ranged {
    public Bow(int x, int y) {
        super(10, 5, new ImageIcon("bin\\bow.jpg"));
    }

    public Bow(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }   
}