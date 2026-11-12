import javax.swing.ImageIcon;


public class chef extends Characters {
    public chef() {
        super(new ImageIcon("bin\\chef.JPG") , 35, 30, 200, 500, 100);
        //however you want to set your x/y values
        setX(25);
        setY(25);

    
    }

    public chef(int x , int y) {
        super(x,y,new ImageIcon("bin\\chef.JPG") , 50, 100, 150, 500, 25, new pizza(x,y));
    }

    public String toString(){
        return "chef";
    
    }
    

}
