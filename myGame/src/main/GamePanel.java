package main;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;

public class GamePanel extends JPanel implements Runnable {
//	sets my tile size and the scale of said tile
	final int originalTileSize = 16;
	final int scale = 3;
//	set my true tile size
	public final int tileSize = originalTileSize * scale;
	final int maxScreenCol = 16;
	final int maxScreenRow = 12;
	final int screenWidth = tileSize * maxScreenCol;
	final int screenHeight = tileSize * maxScreenRow;
//	set FPS
	int FPS = 60;
//	initializing Objects
	KeyHandler keyH = new KeyHandler();
	
	Thread gameThread;
	
	Player player = new Player(this, keyH);
	
	
	int playerX = 100;
	int playerY = 100;
	int playerSpeed = 3;
	
	
	
	public GamePanel () {
		
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
		
	}
	
	public void startGameThread() {
		
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {
//		Setting a draw interval by dividing 1 second in ms to Nano seconds
		double drawInterval = 1000000000/FPS;
//		getting the time my thread needs to sleep by adding my interval to my draw time
		double nextDrawTime = System.nanoTime() + drawInterval;
		
		while (gameThread != null) {
			
			
//			sets game to update 
			update();
			
//			sets game to paint on the screen
			repaint();
			
			
			long remainingTime = (long) (nextDrawTime - System.nanoTime());
			remainingTime = remainingTime / 1_000_000; // convert ns → ms

			if (remainingTime > 0) {
			    try {
			        Thread.sleep(remainingTime);
			    } catch (InterruptedException e) {
			        e.printStackTrace();
			    }
			}

			// prepare next frame
			nextDrawTime += drawInterval;
			
		}	
	}
	public void update() {
		
		player.update();
		
		
	}
	
	public void paintComponent (Graphics g) {
//		using the parent class method paintComponent and using g
		super.paintComponent(g);
//		type converting from Graphics to Graphics2D
		Graphics2D g2 = (Graphics2D)g;
		player.draw(g2);
//		acting as a destructor to release some resources
		g2.dispose();
		
		
		
		
	}
}
	
	


