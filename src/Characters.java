import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.util.ArrayList;

public class Characters {
   
   
    private int x,y,w,h;
    private int range, attack, health, defense, speed;
    private ImageIcon pic;
    private Weapons weapon;
    private ArrayList <Weapons> weapons = new ArrayList<Weapons>();
    private boolean left;
    private boolean up;
    private boolean down;
    private boolean right;

   
    public Characters() {

        x=0;
        y=0;
        w=150;
        h=250;
        pic= new ImageIcon("bin\\\\Warrior.JPG");
        range=10;
        attack=12;
        health=20;
        defense=75;
        speed=100;
        pic= pic;
        left=true;
        
    }


    public void drawChar1(Graphics g2d) {
        g2d.drawImage(pic.getImage(), x, y, w, h,null);
    }






    public Characters( ImageIcon pic, int range, int attack, int health, int defense, int speed) {
   
        this.pic = pic;
        this.range = range;
        this.attack = attack;
        this.health = health;
        this.defense = defense;
        this.speed = speed;
        this.weapon = new Tank();
          x=0;
        y=200;
        w=150;
        h=250;
    }
    public Characters(int x, int y,ImageIcon pic, int range, int attack, int health, int defense, int speed, Weapons weapon) {
        this.x = x;
        this.y = y;
        this.w = 250;
        this.h = 150;
        this.pic = pic;
        this.range = range;
        this.attack = attack;
        this.health = health;
        this.defense = defense;
        this.speed = speed;
        //this.weapon = new Weapons(10, 5, new ImageIcon("bin\\chocolatecakie.png"));
        this.weapon = weapon;
    }
        public Characters(int x, int y,ImageIcon pic, int health, Weapons weapon) {
        this.x = x;
        this.y = y;
        this.w = 250;
        this.h = 150;
        this.pic = pic;
        this.range = 5;
        this.attack = 12;
        this.health = health;
        this.defense = 16;
        this.speed = 40;
        this.weapon = new Weapons(10, 5, new ImageIcon("bin\\musiicnote.png"));
    }


    public void drawChar(Graphics g2d){
        g2d.drawImage(pic.getImage(), x, y, w, h,null);
        //g2d.drawImage(weapon.getPic().getImage(), weapon.getX(), weapon.getY(), weapon.getW(), weapon.getH(), null);
        // System.out.println("drawing weapon at " + weapon.getX() + " " + weapon.getY() + "weapon name: " + weapon.toString());
    }

    private void setArrayList(Weapons w){
        weapons.add(w);
    }
   

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getW() {
        return w;
    }

    public void setW(int w) {
        this.w = w;
    }

    public int getH() {
        return h;
    }

    public void setH(int h) {
        this.h = h;
    }

    public ImageIcon getPic() {
        return pic;
    }

    public void setPic(ImageIcon pic) {
        this.pic = pic;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void move(){

        if(left)
            x-=1;
        else
            x+=1;



        if(up)
            y-=1;
        else if(down)
            y+=1;
        
        if(down)
            y+=1;
        else if(up)
            y-=1;

    }
   
    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setRight(boolean right) {
        this.left = !right;
    }
    public void setUp(boolean up) {
        this.up = up;

        if(up){
            this.down = false;
        }
    }
    public void setDown(boolean down) {
        this.down = down;

        if(down){
            this.up = false;
        }
    }

    public Weapons getWeapon() {
        // TODO Auto-generated method stub
return weapon;
    }

    public void setWeapon(Weapons weapon) {
        this.weapon = weapon;
    }

    public void drawWeapon(Graphics g2d) {
        g2d.drawImage(weapon.getPic().getImage(), weapon.getX(), weapon.getY(), weapon.getW(), weapon.getH(), null);

    }

    public void drawAllWeapons(Graphics g2d) {
        for (Weapons w : weapons) {
            g2d.drawImage(w.getPic().getImage(), w.getX(), w.getY(), w.getW(), w.getH(), null);
        }
    }

    public ArrayList<Weapons> getWeapons() {
        return weapons;
    }

    public void setWeapons(ArrayList<Weapons> weapons) {
        this.weapons = weapons;
    }
    public void clearWeapons() {
        this.weapons.clear();
    }   

    public void drawCharacter(Graphics g2d) {
        g2d.drawImage(pic.getImage(), x, y, w, h, null);
    }
    public void drawCharacterWithWeapons(Graphics g2d) {
        drawCharacter(g2d);
        drawAllWeapons(g2d);
    }




}