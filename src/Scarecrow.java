import javax.swing.ImageIcon;

public class Scarecrow extends Enemies {
    public Scarecrow(int x, int y) {
        super(x,y, new ImageIcon("bin\\crow.jpg"),100, 10,new Bow(x,y));
       
    }
    
}
