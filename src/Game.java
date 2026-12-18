import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Game
 */
public class Game extends JPanel  implements Runnable, KeyListener, MouseListener, MouseMotionListener{
   
   
    private BufferedImage back;
    private ArrayList<Characters> displayChars;
    private Queue<Enemies> enemies;
    private int x, y;
    private int w, h;
    private ArrayList<Characters> characters;
    private String level;
    private Characters mainChar;
    private ArrayList<Weapons> rangedAttack;
    private Queue<Enemies> enemyQueue;
    private Backgrounds background;
    private File saveFile;
    private boolean win;

   
    public Game() {
       
        //This is the music
        Player p = new Player();
        //p.playmusic("track02.wav");
        this.addKeyListener(this);
        this.setFocusable(true);
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        saveFile = new File("save.txt");
        new Thread(this).start();
		    displayChars = setupChars();
        enemyQueue=setEs();
        for(Characters c : (displayChars)) {
			System.out.println(c.toString());
        }
        //background = new Backgrounds();
        level="start";
        //only if you want to have one selected init
		//mainChar = displayChars.get(0);
    win=false;
		rangedAttack = new ArrayList<Weapons>();

	}

public void createSaveFile(){
  try{
      if(saveFile.createNewFile());
      System.out.println("Save file created successfully.");
  
      

  }
  catch(IOException e){
    System.out.println("Error creating save file: ");
    e.printStackTrace();


  }
 
  
}

public void readSaveFile(){
  try{
      Scanner scanner = new Scanner(saveFile);
      while(scanner.hasNextLine()){
        String line = scanner.nextLine();
        System.out.println(line);
      }
      scanner.close(); 
  }
  catch(IOException e){
    System.out.println("Error reading save file: ");
    e.printStackTrace();
  }
}
public void writetoSaveFile(){
  try{
    FileWriter writer = new FileWriter(saveFile);
    writer.write("Some data to write\n");
    if(!win){
      writer.write("game not won");
    }
    writer.close();
    System.out.println("File Written");
  }
  catch(IOException e){
    System.out.println("Error writing to save file: ");
    e.printStackTrace();
  }
}

	public Queue<Enemies> setEs(){
		Queue<Enemies> temp = new LinkedList<>();
		// Initialize enemies here
	

		return temp;	

	}

    public ArrayList<Characters> setupChars() {
        ArrayList<Characters> temp = new ArrayList<>();
        // Initialize characters here
        Characters snoopy = new snoopy(50, 50);
        Characters chef = new chef(800 , 800);
        Characters hayden = new Hayden(325, 25);
        Characters gus = new Gus(425, 25);
        Characters strawberry = new strawberry(525, 25);
        Characters warrior = new warrior(255, 25);
        Characters muffinman = new Muffinman(625, 25);
        Characters Scarecrow = new Scarecrow(725, 25);
        Characters sasser = new Sasser(825, 25);
        Characters charles = new Charles(925, 25);

        temp.add(snoopy);
        temp.add(chef);
        temp.add(hayden);
        temp.add(gus);
        temp.add(strawberry);
        temp.add(warrior);
        temp.add(muffinman);
        temp.add(Scarecrow);
        temp.add(sasser);
        temp.add(charles);
        return temp;  
    }
    public void setupGame() {
        characters = new ArrayList<>();
        rangedAttack = new ArrayList<>();
        enemyQueue = new LinkedList<>();
    }
      public void run()
       {
        try
        {
            while(true)
            {
               Thread.currentThread().sleep(8);
                repaint();
             }
          }catch(Exception e)
          {
          }
        }

        public  void paint(Graphics g){
	  
		  Graphics2D  twoDgraph= (Graphics2D)g;
		
		if(back==null)
		   back = (BufferedImage)(createImage(getWidth(),getHeight()));


		Graphics g2d = back.createGraphics();
	
		
		g2d.clearRect(0,0,getSize().width, getSize().height);
		//start coding here
                      g2d.drawImage(new ImageIcon("src\\Background.JPG").getImage(), 0, 0, getWidth(), getHeight(), this);

        switch(level){
          case "start":
              drawStart(g2d);
             break;
             case "stats":
              drawStats(g2d);
             break;

        }

        //do not delete this line, it draws everythign above
	//do not delte this line of code, it draws everything above
		twoDgraph.drawImage(back, null, 0, 0);

 
        }
        private void drawStart(Graphics g2d){
                  g2d.drawImage(new ImageIcon("src\\Background.JPG").getImage(), 0, 0, getWidth(), getHeight(), this);

          // System.out.println("Drawing start");
          g2d.setColor(Color.WHITE);
          for(Characters c : (displayChars)) {
              c.drawChar(g2d);
              displayChars.get(2).drawChar(g2d);
              //this will display all of them
              g2d.drawString("Range:" + c.getRange(), c.getX(), c.getY() - 10);
          }
        }

      
        private void drawStats(Graphics g2d){
          
          for(Characters c : (displayChars)) {
              c.drawChar(g2d);
              displayChars.get(2).drawChar(g2d);
              //this will display all of them
              g2d.drawString("Range:" + c.getRange(), c.getX(), c.getY() - 10);
          }
          for(Weapons w : mainChar.getWeapons()) {
            w.setX(w.getX() +5);
           // w.setY(w.getY() - 5);
          
            if(
              w.getX() < displayChars.get(2).getX() + displayChars.get(2).getW() &&
               w.getX() + w.getW() > displayChars.get(2).getX() &&
               w.getY() < displayChars.get(2).getY() + displayChars.get(2).getH() &&
               w.getY() + w.getH() > displayChars.get(2).getY()
            ){
              displayChars.get(2).setHealth(
                displayChars.get(2).getHealth() - w.getDamage());
              
                w.setX(-1000);
                w.setY(-1000);


            }

            //haydens bow moves towards snoopy
            for(Weapons M : displayChars.get(2).getWeapons()) {
              M.setX(M.getX() -5);
             M.setY(M.getY() -5);
             
            }
        
          mainChar.drawAllWeapons(g2d);
          displayChars.get(2).drawAllWeapons(g2d);

          g2d.setColor(Color.WHITE);
          g2d.drawString("Range:" + mainChar.getRange(), 100, 100);
          g2d.drawString("Health:" + mainChar.getHealth(), 100, 120);
          g2d.drawString("Damage:" + mainChar.getRange(), 100, 140);
          g2d.drawString("Speed:" + mainChar.getSpeed(), 100, 160);
         g2d.drawString("Hayden Health:" + displayChars.get(3).getHealth(), 100, 200);
         g2d.drawString("Hayden Health:" + displayChars.get(3).getHealth(), 100, 220);
          mainChar.move();
        }
        }
    
      @Override
      public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub
    //  throw new UnsupportedOperationException("Unimplemented method 'mouseDragged'");
      }


      @Override
      public void mouseMoved(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseMoved'");
      }


      @Override
      public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseClicked'");
      
        mainChar=displayChars.get(0);
        level="stats";
       displayChars.get(2).setX(getWidth() - displayChars.get(2).getW() - 20);
        displayChars.get(2).setY(50);

      }
    


      @Override
      public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mousePressed'");
      }


      @Override
      public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseReleased'");
      }


      @Override
      public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        ////throw new UnsupportedOperationException("Unimplemented method 'mouseEntered'");
      }


      @Override
      public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseExited'");
      }


      @Override
      public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'keyTyped'");
      }


      @Override
      public void keyPressed(KeyEvent e) {
        // TODO Auto-generated method stub
        if (e.getKeyCode() == KeyEvent.VK_W){
         
          chocolatecake shot = new chocolatecake();
            mainChar.getX();
          mainChar.getY();

          shot.setX(mainChar.getX());
          shot.setY(mainChar.getY());
        
            if(e.getKeyCode() == KeyEvent.VK_E){
          mainChar.setUp(false);
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
          mainChar.setDown(false);
        }
          mainChar.getWeapons().add(shot);
        }

        //Hayden moves LEFT
        if(e.getKeyCode() == KeyEvent.VK_LEFT){
          displayChars.get(2).setX(displayChars.get(2).getX() - 5);
          System.out.println("Hayden X: " + displayChars.get(2).getX());
        }
        //Hayden moves RIGHT
        if(e.getKeyCode() == KeyEvent.VK_RIGHT){
          displayChars.get(2).setX(displayChars.get(2).getX() + 5);
          System.out.println("Hayden X: " + displayChars.get(2).getX());
        }
        //Hayden moves UP
        if(e.getKeyCode() == KeyEvent.VK_UP){
          displayChars.get(2).setY(displayChars.get(2).getY() - 5);
          System.out.println("Hayden Y: " + displayChars.get(2).getY());
        }
        //Hayden moves DOWN
        if(e.getKeyCode() == KeyEvent.VK_DOWN){  
          displayChars.get(2).setY(displayChars.get(2).getY() + 5);
          System.out.println("Hayden Y: " + displayChars.get(2).getY());
        }

        

        //Hayden shoots with SPACEBAR
        if (e.getKeyCode() == KeyEvent.VK_M){
         
          Bow shot = new Bow(10,5, new ImageIcon("bin\\bow.jpg"));
           displayChars.get(2).getX();
          displayChars.get(2).getY();

          shot.setX(displayChars.get(2).getX());
          shot.setY(displayChars.get(2).getY());
          
        
          
          displayChars.get(2).getWeapons().add(shot);
        }
      
        //throw new UnsupportedOperationException("Unimplemented method 'keyPressed'");
      }


      @Override
      public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
        if (e.getKeyCode() == KeyEvent.VK_A){
          mainChar.setLeft(true);
        }
        if(e.getKeyCode() == KeyEvent.VK_D){
          mainChar.setLeft(false);
        }
       if(e.getKeyCode() == KeyEvent.VK_E){
          mainChar.setUp(true);
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
          mainChar.setDown(true);
        }

      }
    }   

    

