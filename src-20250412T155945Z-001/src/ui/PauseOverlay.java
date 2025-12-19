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
import static utilz.Constants.PauseButton.SOUND_SIZE;
import utilz.*;
import utilz.Constants.UI.URMButtons;
import utilz.Constants.VolumeButtons;

/**
 *
 * @author vu
 */
public class PauseOverlay {
    private BufferedImage backgroundImg;
    private int bgX,bgY,bgW,bgH;
    private SoundButton musicButton,sfxButton;
    private UrmButton menuB,replayB,unpauseB;
    private Playing playing;
    private VolumeButton volumeButton; 
    public PauseOverlay(Playing playing){
        this.playing=playing;
        loadBackground();
        createSoundButtons();
        createUrmButtons();
        createVolumeButtons();
    }
    private void createVolumeButtons(){
        int vX= (int) (309*Game.SCALE);
        int vY = (int) (278*Game.SCALE);
        this.volumeButton = new VolumeButton(vX,vY,VolumeButtons.SLIDER_WIDTH,VolumeButtons.VOLUME_HEIGHT);
    }
    private void createUrmButtons(){
        int menuX = (int)(313*Game.SCALE);
        int replayX = (int)(387 * Game.SCALE);
        int unpauseX = (int)(462 * Game.SCALE);
        int bY = (int) (325 * Game.SCALE);
        
        menuB = new UrmButton(  menuX,    bY,URMButtons.URM_SIZE,URMButtons.URM_SIZE,2);
        replayB = new UrmButton(replayX,  bY,URMButtons.URM_SIZE,URMButtons.URM_SIZE,1);
        unpauseB = new UrmButton(unpauseX, bY,URMButtons.URM_SIZE,URMButtons.URM_SIZE,0);
    }
    private void createSoundButtons(){
        int soundX =(int)(450*Game.SCALE);
        int musicY =(int)(140*Game.SCALE);
        int sfxY =(int)(186*Game.SCALE);
        musicButton = new SoundButton(soundX,musicY,SOUND_SIZE,SOUND_SIZE);
        sfxButton = new SoundButton(soundX,sfxY,SOUND_SIZE,SOUND_SIZE);
    }
    private void loadBackground(){
        backgroundImg = LoadSave.GetSpriteAtLas(LoadSave.PAUSE_BACKGROUND);
        bgW = (int) (backgroundImg.getWidth() * Game.SCALE);
        bgH = (int) (backgroundImg.getHeight() * Game.SCALE);
        bgX = Game.GAME_WIDTH/2 -bgW/2;
        bgY= (int) (25*Game.SCALE);
    }
    public void update(){
        musicButton.update();
        sfxButton.update();
        
        this.menuB.update();
        this.replayB.update();
        this.unpauseB.update();
        
        this.volumeButton.update();
        
    }
    public void draw(Graphics g){
        g.drawImage(backgroundImg, bgX, bgY, bgW, bgH, null);
        
        musicButton.draw(g);
        sfxButton.draw(g);
        
        this.menuB.draw(g);
        this.replayB.draw(g);
        this.unpauseB.draw(g);
        
        this.volumeButton.draw(g);
        
        
    }
   public void mouseMoved(MouseEvent e){
       musicButton.setMouseOver(false);
       sfxButton.setMouseOver(false);
       menuB.setMouseOver(false);
       replayB.setMouseOver(false);
       unpauseB.setMouseOver(false);
       volumeButton.setMouseOver(false);
       
       
       
       if(this.isIn(e,musicButton))
           musicButton.setMouseOver(true);
       else if(this.isIn(e,sfxButton))
           sfxButton.setMouseOver(true);
       else if(this.isIn(e, menuB))
           menuB.setMouseOver(true);
       else if(this.isIn(e, unpauseB))
           unpauseB.setMouseOver(true);
       else if(this.isIn(e, replayB))
           replayB.setMouseOver(true);
       else if(this.isIn(e, volumeButton))
           volumeButton.setMouseOver(true);
   }
   public void mouseReleased(MouseEvent e){
       if(isIn(e,musicButton)){
           if(musicButton.isMousePressed())
               musicButton.setMuted(!musicButton.isMuted());
       }else if(isIn(e,sfxButton)){
           if(sfxButton.isMousePressed())
               sfxButton.setMuted(!sfxButton.isMuted());
       }else if(isIn(e,menuB)){
           if(menuB.isMousePressed()){
               Gamestate.state=Gamestate.MENU;
               playing.unpauseGame();
           }
       }else if(isIn(e,replayB)){
           if(replayB.isMousePressed()){
                playing.resetAll();
                
           }
       }else if(isIn(e,unpauseB)){
           if(unpauseB.isMousePressed())
              playing.unpauseGame();
       }
       
       musicButton.resetBools();
       sfxButton.resetBools();
       menuB.resetBools();
       replayB.resetBools();
       unpauseB.resetBools();
       volumeButton.resetBools();
   }
   public void mousePressed(MouseEvent e){
       if(isIn(e,musicButton))
           musicButton.setMousePressed(true);
       else if(isIn(e,sfxButton))
           sfxButton.setMousePressed(true);
       else if(this.isIn(e, menuB))
           menuB.setMousePressed(true);
       else if(this.isIn(e, unpauseB))
           unpauseB.setMousePressed(true);
       else if(this.isIn(e, replayB))
           replayB.setMousePressed(true);
       else if(this.isIn(e, volumeButton))
           volumeButton.setMousePressed(true);
   }
   public void mouseDragged(MouseEvent e){
       if(volumeButton.isMousePressed()){
           volumeButton.changeX(e.getX());
                   
       }
   }
   private boolean isIn(MouseEvent e, PauseButton b){
       return b.getBounds().contains(e.getX(),e.getY());

   }
}



