import javax.swing.ImageIcon;

public class stawbcheese extends Ranged {
    public stawbcheese(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\cakecheese.png"));
    }

    public stawbcheese(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }

    public stawbcheese() {
        //TODO Auto-generated constructor stub
    }   
}