import java.awt.Graphics;
import javax.swing.ImageIcon;


public class Enemies extends Characters{
   


    public Enemies(){
      super();


    }


    public Enemies(int x, int y, ImageIcon pic, int health, int speed, Weapons weap) {
      super(x,y,pic, health,weap);
      setSpeed(speed);
    }

}