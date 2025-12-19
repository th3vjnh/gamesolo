/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import gamestates.Playing;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import level.Level;
import utilz.Constants.EnemyConstants;
import utilz.LoadSave;

/**
 *
 * @author vu
 */
public class EnemyManager {
    
    private Playing playing;
    private BufferedImage[][] crabbyArr;
    private ArrayList<Crabby> crabbies = new ArrayList<>();
    
    public EnemyManager(Playing playing){
        this.playing = playing;
        loadEnemyImgs();

    }
    
    public  void loadEnemies(Level level) {
        crabbies = level.getCrabs();
        
    }
    public void update(int[][] lvlData , Player player){
        boolean isAnyActive = false;
        for(Crabby c : crabbies)
            if(c.isActive()) {
                c.update(lvlData , player);
                isAnyActive =true;
            }
        if(!isAnyActive)
            playing.setLevelCompleted(true);
    }
    
    public void draw(Graphics g , int xLvlOffset){
        drawCrabs(g , xLvlOffset);
    }
    private void drawCrabs(Graphics g , int xLvlOffset) {
        for(Crabby c : crabbies){
            if(c.isActive()){
                g.drawImage(crabbyArr[c.getState()][c.getAniIndex()],
                    (int) c.getHitbox().x - xLvlOffset -EnemyConstants.CRABBY_DRAWOFFSET_X + c.flipX(),
                    (int) c.getHitbox().y -EnemyConstants.CRABBY_DRAWOFFSET_Y,
                    EnemyConstants.CRABBY_WIDTH * c.flipW(),
                    EnemyConstants.CRABBY_HEIGHT,
                    null);
//                c.drawHitbox(g, xLvlOffset);
//                c.drawAttackBox(g, xLvlOffset);
            }
        }
    }
    
    public void checkEnemyHit(Rectangle2D.Float attackBox) {
        for(Crabby c: crabbies)
            if(c.isActive())
                if(attackBox.intersects(c.getHitbox())) {
                    c.hurt(10);
                    return;
                }
    }
    
    
    private void  loadEnemyImgs() {
        crabbyArr = new BufferedImage[5][9];
        BufferedImage temp = LoadSave.GetSpriteAtLas(LoadSave.CRABBY_SPRITE);
        for(int i =0 ; i< crabbyArr.length;i++)
            for(int j =0; j<crabbyArr[i].length;j++)
                crabbyArr[i][j] = temp.getSubimage(j*EnemyConstants.CRABBY_WIDTH_DEFAULT, i*EnemyConstants.CRABBY_HEIGHT_DEFAULT,EnemyConstants.CRABBY_WIDTH_DEFAULT , EnemyConstants.CRABBY_HEIGHT_DEFAULT);
    }

    public void resetAllEnemies() {
        for(Crabby c:crabbies){
            c.resetEnemy();
        }
    }
}
