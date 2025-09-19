package main;
import javax.swing.JFrame;

public class Main {
	public static void main(String[] args) {
	    JFrame window = new JFrame("Hello JFrame");
	    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    window.setResizable(false);
	    window.setTitle("My Game");
	    
	    GamePanel gamePanel = new GamePanel();
//	    adds my created instance of JPanel and packs it onto my window
	    window.add(gamePanel);
	    window.pack();
	    
	    window.setLocationRelativeTo(null);
	    window.setVisible(true);
	    gamePanel.startGameThread();
	    
	    
	}
}
