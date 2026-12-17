import javax.swing.ImageIcon;

    
public class strawberry extends Characters {
    public strawberry() {
        super(new ImageIcon("bin\\berry.png") , 35, 30, 200, 500, 100);
        //however you want to set your x/y values
        setX(25);
        setY(25);

    
    }

    public strawberry(int x , int y) {
        super(x,y,new ImageIcon("bin\\berry.png") , 50, 100, 150, 500, 25, new stawbcheese(x,y));
    }

}

