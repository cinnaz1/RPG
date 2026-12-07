import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame{

	
	public Main () {
		super("Ms. Woolweaver's Awesome Project");
		setSize(Toolkit.getDefaultToolkit().getScreenSize().width, Toolkit.getDefaultToolkit().getScreenSize().height);

		Game play = new Game();
		((Component) play).setFocusable(true);
		Color RoyalBlue = new Color(7,0,51);
		
		
		setBackground(RoyalBlue);
		
		
		getContentPane().add(play);
		
		setVisible(true);
		addWindowListener(new WindowListener(){

			@Override
			public void windowActivated(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowActivated'");
			}

			@Override
			public void windowClosed(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowClosed'");
			}

			@Override
			public void windowClosing(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowClosing'");
				play.writetoSaveFile();
			}

			@Override
			public void windowDeactivated(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowDeactivated'");
			}

			@Override
			public void windowDeiconified(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowDeiconified'");
			}

			@Override
			public void windowIconified(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowIconified'");
			}

			@Override
			public void windowOpened(WindowEvent e) {
				// TODO Auto-generated method stub
				//throw new UnsupportedOperationException("Unimplemented method 'windowOpened'");
				play.createSaveFile();
				play.readSaveFile();

			}   });

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	

	public static void main(String[] args) {
		Main run = new Main();
		

	}


}
