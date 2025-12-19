/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package level;

import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import main.Game;
import utilz.LoadSave;

/**
 *
 * @author vu
 */
public class LevelManager {
    private Game game;
    private BufferedImage[] levelSprite;
    private ArrayList<Level> levels;
    private int lvlIndex =0;
    public LevelManager(Game game){
        this.game=game;
        importOutsideSprites();
        levels = new ArrayList<>();
        buldAllLevels();
    }
    
    private void buldAllLevels() {
        BufferedImage[] allLevels = LoadSave.GetAllLevels();
        for(BufferedImage img : allLevels)
            levels.add(new Level(img));
    }
    
    public void draw(Graphics g ,int lvlOffset){
        for(int j=0;j<Game.TILES_IN_HEIGHT;j++)
            for(int i=0;i<levels.get(lvlIndex).getLvlData()[0].length;i++){
                int index = levels.get(lvlIndex).getSpriteIndex(i,j);
                g.drawImage(levelSprite[index], Game.TILES_SIZE*i - lvlOffset, Game.TILES_SIZE*j,Game.TILES_SIZE,Game.TILES_SIZE, null);
            } 
        
    }
    public void update(){
        
    }

    private void importOutsideSprites() {
        BufferedImage img = LoadSave.GetSpriteAtLas(LoadSave.LEVEL_ATLAS);
        this.levelSprite = new BufferedImage[48];
        for(int j=0;j<4;j++)
            for(int i=0;i<12;i++){
                int index =12*j + i; 
                levelSprite[index]=img.getSubimage(i*32, j*32, 32, 32);
            }
    }
    public Level getCurrentLevel(){
        return this.levels.get(lvlIndex);
    }
    
    public int getAmountOfLevels() {
        return this.levels.size();
    }

    public void loadNextLevel() {
        lvlIndex++;
        if(lvlIndex >= levels.size()) {
            lvlIndex =0;
            Gamestate.state = Gamestate.MENU;
        }
        
        Level newLevel = levels.get(lvlIndex);
        game.getPlaying().getEnemyManager().loadEnemies(newLevel);
        game.getPlaying().getPlayer().loadLvlData(newLevel.getLvlData());
        game.getPlaying().setMaxLvlOffset(newLevel.getLvlOffset());
    }
}
