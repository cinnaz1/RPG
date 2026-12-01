import javax.swing.ImageIcon;

public class Backgrounds extends Game {
    private ImageIcon Back;
    private int x, y;


    public Backgrounds() {
       // Back = new ImageIcon("bin\\Background.JPG");
    }
    
    public void setBackground(ImageIcon background , int x, int y) {
      //  Back = background;
        this.x = x;
        this.y = y;
    }
    public ImageIcon getBack() {
        return Back;
    }

}
