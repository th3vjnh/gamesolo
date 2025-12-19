/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import gamestates.*;
import java.awt.Graphics;

/**
 *
 * @author vu
 */
public class Game implements Runnable{
    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;
    private final int FPS_SET=120;
    private final int UPS_SET=200;
    
    private Playing playing;
    private Menu menu;
    
    public static final int TILE_DEFAULT_SIZE =32;
    public static final float SCALE = 1.5f;
    public static final int TILES_IN_WIDTH = 26;
    public static final int TILES_IN_HEIGHT = 14;
    public static final int TILES_SIZE = (int) (TILE_DEFAULT_SIZE * SCALE);
    public static final int GAME_WIDTH = TILES_SIZE * TILES_IN_WIDTH;
    public static final int GAME_HEIGHT = TILES_SIZE * TILES_IN_HEIGHT;
    
      
    public Game(){    
        initClass();
        
        gamePanel = new GamePanel(this);
        gameWindow = new GameWindow(gamePanel);
        gamePanel.setFocusable(true);
        gamePanel.requestFocus();
        
        startGameLoop();
       
    }
     private void initClass() {
       menu = new Menu(this);
       playing = new Playing(this);
    }
     
    private void startGameLoop(){
        gameThread= new Thread(this);
        gameThread.start();
    }
       
    private void update() {
        
        switch(Gamestate.state){
            case PLAYING:
                playing.update();
                break;
            case MENU:
                menu.update();
                break;
            case OPTIONS:
                
                break;
            case QUIT:
                System.exit(0);
                break;
            default:
                break;
            
        }
    }
    
    public void render(Graphics g){
        switch(Gamestate.state){
            case MENU:
                menu.draw(g);
                break;
            case PLAYING:
                playing.draw(g);
                break;
            default:
                break;
            
        }
    }
    
    @Override
    public void run() {
        int frames=0;
        int updates=0;
        
        long lastCheck=System.currentTimeMillis();
        
        
        double timePerframe=1000000000.0/FPS_SET;
        double timePerUpdate =1000000000.0/UPS_SET;
        
        
        long previousTime=System.nanoTime();
        
        double deltaU=0;
        double deltaF=0;
        while(true){
            long currentTime=System.nanoTime();
            
            deltaU+=(currentTime - previousTime)/timePerUpdate;
            deltaF+=(currentTime - previousTime)/timePerframe;
            
            previousTime=currentTime;
            if(deltaU >=1){
                update();
                updates++;
                deltaU--;
            }
            
            if(deltaF>=1){
                gamePanel.repaint();
                frames++;
                deltaF--;
            }
        if(System.currentTimeMillis()-lastCheck>=1000){
            lastCheck=System.currentTimeMillis();
            System.out.println("FPS :" +frames + " UPS : "+updates);
            frames=0;
            updates=0;
        }
        }
    }
     public void windowFocusLost(){
        if(Gamestate.state == Gamestate.PLAYING)
            playing.windowFocusLost();
    }
     public Menu getMenu(){
         return this.menu;
     }
     public Playing getPlaying(){
         return this.playing;
     }
}
