import javax.swing.ImageIcon;


public class Tank extends Ranged {
    public Tank() {
        super(30, 25, new ImageIcon("tank.png") );
        //however you want to set your x/y values
        setX(100);
        setY(100);

    
    }

    public Tank(int damage) {
        super(damage, 25, new ImageIcon("tank.png") );
    }

    public String toString(){
        return "Tank";
    
    }
    

}
 