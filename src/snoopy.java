import javax.swing.ImageIcon;


public class snoopy extends Characters {
    public snoopy() {
        super(new ImageIcon("bin\\snoopy.JPG") , 35, 30, 200, 500, 100);
        //however you want to set your x/y values
        setX(25);
        setY(25);

    
    }

    public snoopy(int x , int y) {
        super(x,y,new ImageIcon("bin\\snoopy.JPG") , 50, 100, 150, 500, 25, new chocolatecake(x,y));
    }

}