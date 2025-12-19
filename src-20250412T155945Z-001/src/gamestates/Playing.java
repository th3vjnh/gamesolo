/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamestates;

import entities.EnemyManager;
import entities.Player;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.Random;
import level.LevelManager;
import main.Game;
import ui.GameOverOverlay;
import ui.LevelCompletedOverlay;
import ui.PauseOverlay;
import utilz.Constants.Enviroment;
import utilz.LoadSave;

/**
 *
 * @author vu
 */
public class Playing extends State implements Statemethods{
    private Player player;
    private LevelManager levelManager;
    private EnemyManager enemyManager;
    private boolean paused=false;
    private PauseOverlay pauseOverlay;
    private LevelCompletedOverlay levelCOmpletedOverlay;
    
    private int xLvOffset;
    private int leftBorder = (int) (0.2*Game.GAME_WIDTH);
    private int rightBoder =(int) (0.8*Game.GAME_WIDTH);
    private int maxLvOffsetX ;
    
    private BufferedImage backgroungImg,bigCloud,smallCloud;
    private int[] smallCloudsPos;
    private Random rd = new Random();
    
    private boolean gameOver = false;
    private GameOverOverlay gameOverOverlay ;
    private boolean lvlCompleted = false;
    private boolean playerDying =false;

    public Playing(Game game) {
        super(game);
        this.initClass(); 
        backgroungImg = LoadSave.GetSpriteAtLas(LoadSave.PLAYING_BACKGROUND_IMG);
        bigCloud = LoadSave.GetSpriteAtLas(LoadSave.BIG_CLOUDS);
        smallCloud = LoadSave.GetSpriteAtLas(LoadSave.SMALL_CLOUDS);
        smallCloudsPos = new int[8];
        for(int i=0;i<this.smallCloudsPos.length;i++) 
            this.smallCloudsPos[i] = (int)(90 * Game.SCALE) +  rd.nextInt((int)(100*Game.SCALE));
         
        this.calcLvOffset();
        this.loadStartLevel();
    }
    
    private void initClass() {
        levelManager = new LevelManager(game);
        enemyManager  = new  EnemyManager(this);
        player = new Player(200,200,(int)(64 * Game.SCALE), (int)(40 * Game.SCALE),this);
        player.loadLvlData(levelManager.getCurrentLevel().getLvlData());
        pauseOverlay = new PauseOverlay(this);
        gameOverOverlay = new GameOverOverlay(this);
        levelCOmpletedOverlay = new LevelCompletedOverlay(this);
    }
    
    private void calcLvOffset() {
        this.maxLvOffsetX = levelManager.getCurrentLevel().getLvlOffset();
    }
    
    private void loadStartLevel() {
        enemyManager.loadEnemies(levelManager.getCurrentLevel());
    }
    
    public void loadNextLevel() {
        this.resetAll();
        levelManager.loadNextLevel();
    }
    
    
    
    public Player getPlayer(){
        return this.player;
    }
    public void windowFocusLost(){
        player.resetDirBooleans();
    }

    public void unpauseGame(){
        this.paused=false;
    }
            
            
    @Override
    public void update() {
        if(paused) {
            pauseOverlay.update();
        }else if(lvlCompleted) {
            levelCOmpletedOverlay.update();
        }else if(gameOver) {
            gameOverOverlay.update();
        }else if(playerDying) {
            player.update();
        }else {
            levelManager.update();
            enemyManager.update(levelManager.getCurrentLevel().getLvlData(),player);
            player.update();
            checkCloseToBorder();
        }
        
        
    }
    
    private void checkCloseToBorder(){
        int playerX = (int) player.getHitbox().x;
        int diff = playerX - xLvOffset;
        
        if(diff> rightBoder)
            xLvOffset += diff - rightBoder;
        else if(diff < leftBorder)
            xLvOffset += diff - leftBorder;
        
        if(xLvOffset > maxLvOffsetX)
            xLvOffset = maxLvOffsetX;
        else if(xLvOffset < 0)
            xLvOffset =0;
        
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroungImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        drawClouds(g);
        
        levelManager.draw(g,xLvOffset);
        player.render(g,xLvOffset);
        enemyManager.draw(g , xLvOffset);
        
        if(paused){
            g.setColor(new Color(0,0,0,150));
            g.fillRect(0,0,Game.GAME_WIDTH,Game.GAME_HEIGHT);
            pauseOverlay.draw(g);
        }else if(gameOver)
            gameOverOverlay.draw(g);
        else if(lvlCompleted)
            levelCOmpletedOverlay.draw(g);
    }
    
    
    private void drawClouds(Graphics g){
        for(int i=0;i<3;i++)
            g.drawImage(bigCloud, i * Enviroment.BIG_CLOUD_WIDTH -(int)(this.xLvOffset*0.3), (int)(204 * Game.SCALE), Enviroment.BIG_CLOUD_WIDTH, Enviroment.BIG_CLOUD_HEIGHT, null);
        
        for(int i=0;i<smallCloudsPos.length;i++)
            g.drawImage(smallCloud,Enviroment.SMALL_CLOUD_WIDTH * 4 * i - (int)(this.xLvOffset*0.7), smallCloudsPos[i], Enviroment.SMALL_CLOUD_WIDTH, Enviroment.SMALL_CLOUD_HEIGHT, null);
    
    }
    public void resetAll() {
        this.gameOver = false;
        this.paused = false;
        this.playerDying =false;
        player.resetAll();
        enemyManager.resetAllEnemies();
        lvlCompleted = false;   
    }
    
    public void setLevelCompleted(boolean levelCompleted) {
        this.lvlCompleted = levelCompleted;
    }
    
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    
    public void checkEnemyHit(Rectangle2D.Float attackBox) {
        enemyManager.checkEnemyHit(attackBox);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(!this.gameOver)
           if(e.getButton()==MouseEvent.BUTTON1)
            player.setAttacking(true);
           
    }

    public void mouseDragged(MouseEvent e){
        if(!this.gameOver)
            if(paused)
                pauseOverlay.mouseDragged(e);
    }
    @Override
    public void mousePressed(MouseEvent e) {
        if(!this.gameOver) {
            if(paused)
                pauseOverlay.mousePressed(e);
            else if(lvlCompleted)
                levelCOmpletedOverlay.mousePressed(e);
        }else 
            gameOverOverlay.mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if(!this.gameOver) {
            if(paused)
                pauseOverlay.mouseReleased(e);
            else if(lvlCompleted)
                levelCOmpletedOverlay.mouseRealeased(e);
        }else 
            gameOverOverlay.mouseRealeased(e);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if(!this.gameOver) {
            if(paused)
                pauseOverlay.mouseMoved(e);
            else if(lvlCompleted)
                levelCOmpletedOverlay.mouseMoved(e);
        }else 
            gameOverOverlay.mouseMoved(e);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(this.gameOver)
            gameOverOverlay.keyPressed(e);
        else
            switch(e.getKeyCode()){
                case KeyEvent.VK_A:
                    player.setLeft(true);
                    break;
                case KeyEvent.VK_D:
                    player.setRight(true);
                    break;
                case KeyEvent.VK_SPACE:
                    player.setJump(true);
                    break;
                case KeyEvent.VK_ESCAPE:
                    this.paused =!paused;
                    break;
       }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(!this.gameOver)
            switch(e.getKeyCode()){
                case KeyEvent.VK_A:
                    player.setLeft(false);
                    break;
                case KeyEvent.VK_D:
                    player.setRight(false);
                    break;
                case KeyEvent.VK_SPACE:
                    player.setJump(false);
                    break;
        }
    }
    
    public EnemyManager getEnemyManager() {
        return this.enemyManager;
    }
    
    public void setMaxLvlOffset(int lvlOffset) {
        this.maxLvOffsetX = lvlOffset;
    }

    public void setPlayerDying(boolean playerDying) {
        this.playerDying = playerDying;
    }


}
