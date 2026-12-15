import javax.swing.ImageIcon;

public class chocolatecake extends Ranged {
    public chocolatecake(int x, int y) {
        super( 10, 5, new ImageIcon("bin\\chocolatecakie.png"));
    }

    public chocolatecake(int damage, int attackSpeed, ImageIcon pic) {
        super(damage, attackSpeed, pic);
    }

    public chocolatecake() {
        //TODO Auto-generated constructor stub
    }   
}