import javax.swing.ImageIcon;

public class spiderman extends Enemies {
    public spiderman(int x, int y) {
        super(x,y, new ImageIcon("bin\\cobwebv.jpg"),100, 10,new Bow(x,y));
       
    }
    
}
