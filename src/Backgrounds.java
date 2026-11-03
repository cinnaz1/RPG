
import javax.swing.ImageIcon;

public class Backgrounds extends Game {
    private ImageIcon Background;

    public ImageIcon getBackground() {
        return Background;
    }

    public void paint(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;
        if(Background == null) {
            back(BufferedImage)( (createImage(getWidth(), getHeight())));


            Graphics g2d = back.createGraphics();
            Color : Gold = new Color(255,223,0);
            g2d.setColor(Gold);
            g2d.clearRect(0,0,getSize().width, getSize().height);
            g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
            g2d.setFont(new Font("Arial", Font.PLAIN, 20));
        }

    }

    public Backgrounds(ImageIcon background) {
        Background = background;
    }

    public void setBackground(ImageIcon background) {
        Background = background;
    }

}
