/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import gamestates.Gamestate;
import gamestates.Playing;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import main.Game;
import utilz.Constants.UI.URMButtons;
import utilz.LoadSave;

/**
 *
 * @author vu
 */
public class LevelCompletedOverlay {
    
    private Playing playing;
    private UrmButton menu,next;
    private BufferedImage img;
    private int bgX,bgY,bgW,bgH;
    
    public LevelCompletedOverlay(Playing playing){
        this.playing = playing;
        initImg();
        initButtons();
    }
    
    private void initImg(){
        img = LoadSave.GetSpriteAtLas(LoadSave.COMPLETED_IMG);
        this.bgW = (int) (img.getWidth() * Game.SCALE);
        this.bgH = (int) (img.getHeight() * Game.SCALE);
        this.bgX = Game.GAME_WIDTH/2 - bgW/2;
        this.bgY = (int) (75 * Game.SCALE);
    }
    
    private void initButtons() {
        int menuX =(int) (330*Game.SCALE);
        int nextX =(int) (445*Game.SCALE);
        int y = (int) (195 * Game.SCALE);
        next = new UrmButton(nextX, y, URMButtons.URM_SIZE,URMButtons.URM_SIZE , 0);
        menu = new UrmButton(menuX, y, URMButtons.URM_SIZE,URMButtons.URM_SIZE , 2);
        
    }
    
    public void draw(Graphics g) {
        g.drawImage(img, bgX, bgY, bgW, bgH, null);
        next.draw(g);
        menu.draw(g);
    }
    
    public void update() {
        next.update();
        menu.update();
    }
    
    private boolean isIn(UrmButton b,MouseEvent e) {
        return b.getBounds().contains(e.getX(),e.getY());
    }
    
    public void mouseMoved(MouseEvent e) {
        next.setMouseOver(false);
        menu.setMouseOver(false);
        
        if(isIn(menu,e))
            menu.setMouseOver(true);
        else if(isIn(next,e))
            next.setMouseOver(true);
    }
    
    public void mouseRealeased(MouseEvent e) {
        if(isIn(menu,e)){
            if(menu.isMousePressed())
                playing.resetAll();
            Gamestate.state = Gamestate.MENU;
        }
        else if(isIn(next,e))
            if(next.isMousePressed())
                playing.loadNextLevel();
        
        menu.resetBools();
        next.resetBools();
            
    }
    
    public void mousePressed(MouseEvent e) {
        if(isIn(menu,e))
            menu.setMousePressed(true);
        else if(isIn(next,e))
            next.setMousePressed(true);
    }
    
}
