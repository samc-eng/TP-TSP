package com.minicraft;

import java.awt.Canvas;
import java.awt.Dimensions;
import javax.swing.JFrame;

public class Game extends Canvas implements Runnable {
	public static final int WIDTH = 160;
	public static final int HEIGHT = 120;
    public static final int SCALE = 4;
    public static final String NAME = "Minicraft Clone";
    
    private Thread thread;
    private boolean running = false;
    
    public Game() {
    	Dimension size = new Dimension(WIDTH*SCALE, HEIGHT*SCALE);
    	
    	setPreferredSize(size);
    	setMinimumSize(size);
    	setMaximumSize(size);
    	
    	setFocusable(true);
    }
    
    public static void main(String[] args) {
    	Game game = new Game();
    	
    	JFrame frame = new JFrame(NAME);
    	
    	frame.pack();
    	frame.setResizable(false);
    	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	frame.setLocationrelativeTo(null);
    	frame.setVisible(true);
    }
}
