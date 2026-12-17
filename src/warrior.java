import javax.swing.ImageIcon;

public class warrior extends Characters {
    public warrior() {
        super(new ImageIcon("bin\\track02.wav") , 35, 30, 200, 500, 100);
        //however you want to set your x/y values
        setX(100);
        setY(100);
    
    }

    public warrior(int x , int y) {
        super(x,y,new ImageIcon("bin\\track02.wav") , 50, 100, 150, 500, 25, new Tank());
    }

    public String toString(){
        return "warrior";
    
    }
    
}
