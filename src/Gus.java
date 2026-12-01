import javax.swing.ImageIcon;

public class Gus extends Characters {
   public Gus() {
        super(new ImageIcon("image.png") , 35, 30, 200, 500, 100);
        //however you want to set your x/y values
        setX(25);
        setY(25);

    
    }

    public Gus(int x , int y) {
        super(x,y,new ImageIcon("image.png") , 50, 100, 150, 500, 25, new musicnote(x,y));
    }
}

