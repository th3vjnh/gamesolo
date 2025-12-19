/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package level;

import entities.Crabby;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import main.Game;
import utilz.HelpMethods;

/**
 *
 * @author vu
 */
public class Level {
    private BufferedImage img;
    private int[][] lvlData;
    private ArrayList<Crabby> crabs;
    private int lvlTilesWide ;
    private int maxTileOffset ;
    private int maxLvOffsetX;
    
    
    public Level(BufferedImage img){
        this.img = img;
        createLevelData();
        createEnemies();
        calcLvlOffset();
    }
    
    private void createLevelData() {
        this.lvlData = HelpMethods.GetLevelData(img);
    }
    
    private void createEnemies() {
        this.crabs = HelpMethods.GetCrabs(img);
    }
    
    private void calcLvlOffset() {
        lvlTilesWide = img.getWidth(); 
        maxTileOffset =  lvlTilesWide - Game.TILES_IN_WIDTH;
        maxLvOffsetX = Game.TILES_SIZE * maxTileOffset;
    }
    
    public int getSpriteIndex(int x, int y) {
	return lvlData[y][x];
	}
    public int[][] getLvlData(){
        return this.lvlData;
    }
    public int getLvlOffset() {
        return  this.maxLvOffsetX;
    }
    public ArrayList<Crabby> getCrabs() {
        return this.crabs;
    }
}
