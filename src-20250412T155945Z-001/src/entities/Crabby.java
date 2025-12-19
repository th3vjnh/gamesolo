/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.awt.geom.Rectangle2D;
import main.Game;
import utilz.Constants;
import utilz.Constants.EnemyConstants;

/**
 *
 * @author vu
 */
public class Crabby extends Enemy{
    
    private int attackBoxOffsetX;
    
    public Crabby(float x, float y) {
        super(x, y, EnemyConstants.CRABBY_WIDTH,EnemyConstants.CRABBY_HEIGHT, EnemyConstants.CRABBY);
        super.initHitbox((int) (22 * Game.SCALE),(int)(19*Game.SCALE));
        initAttackBox();
    }
    
    private void initAttackBox() {
        this.attackBox = new Rectangle2D.Float(x, y, (int)(82 * Game.SCALE), (int)(19*Game.SCALE));
        attackBoxOffsetX =(int)(30* Game.SCALE);
    }
    
    public void update(int[][] lvlData ,  Player player){
        updateBehavior(lvlData , player);
        super.updateAnimationTick();
        updateAttackBox();
    }
    
    private void updateAttackBox() {
        attackBox.x = hitbox.x - attackBoxOffsetX;
        attackBox.y = hitbox.y;
    }
    
    
    private void updateBehavior(int[][] lvlData , Player player){
        if(firstUpdate)
           firstUpdateCheck(lvlData);
        
        if(inAir)
           updateInAir(lvlData);                 
        else{
            switch(state){
                case EnemyConstants.IDLE:
                    super.newState(EnemyConstants.RUNNING);
                    break;
                case EnemyConstants.RUNNING:
                    if(super.canSeePlayer(lvlData, player)){
                        super.turnTowardsPlayer(player);
                        if(super.isPlayerCloseForAttack(player))
                            super.newState(EnemyConstants.ATTACK);
                    }
                    move(lvlData);
                    break;
                case EnemyConstants.ATTACK:
                    if(aniIndex ==0)
                        attackChecked=false;
                    if(aniIndex == 3 && !attackChecked)
                        super.checkPlayerHit(attackBox,player);
                    break;
                case EnemyConstants.HIT:
                    break;
            }
            
        }
    }
    
    public int flipX() {
        if(walkDir == Constants.Direction.RIGHT )
            return width;
        else 
            return 0;
    }
    public int flipW(){
        if(this.walkDir== Constants.Direction.RIGHT)
            return -1;
        else 
            return 1;
    }
    
}
