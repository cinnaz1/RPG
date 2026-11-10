
import javax.swing.ImageIcon;

public class Backgrounds extends Game {
    private ImageIcon Back;


    public Backgrounds() {
        Back = new ImageIcon("bin\\Background.JPG");
    }
  /*   public Backgrounds(ImageIcon background) {
        Back = background;
    } */

    public void setBackground(ImageIcon background) {
        Back = background;
    }
    public ImageIcon getBack() {
        return Back;
    }

}
