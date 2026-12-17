import javax.swing.ImageIcon;

public class Muffinman extends Enemies {
    public Muffinman(int x, int y) {
        super(x,y, new ImageIcon("bin\\muffinmannnn.jpg"),100, 10,new Bow(x,y));
       
    }
    
}
