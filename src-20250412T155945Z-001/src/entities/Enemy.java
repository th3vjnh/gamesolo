/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.awt.geom.Rectangle2D;
import main.Game;
import utilz.Constants;
import utilz.Constants.EnemyConstants;
import utilz.HelpMethods;

/**
 *
 * @author vu
 */
public abstract class Enemy extends Entity {
    
    protected int enemyType;
    protected boolean firstUpdate = true;
    protected int walkDir = Constants.Direction.LFET;
    protected int tileY;
    protected float attackDistance = Game.TILES_SIZE;
    protected boolean active =true;
    protected boolean attackChecked ;
    
    
    public Enemy(float x, float y, int width, int height , int enemyType) {
        super(x, y, width, height);
        this.enemyType = enemyType;
        this.walkSpeed = 0.3f * Game.SCALE;
        maxHealth = Constants.EnemyConstants.GetMaxHealth(enemyType);
        this.currentHealth = maxHealth;
    }
    protected void firstUpdateCheck(int[][] lvlData){
         if(!HelpMethods.IsEntityOnFloor(hitbox, lvlData))
                inAir=true;
            firstUpdate = false;
    }
    
    protected void updateInAir(int[][] lvlData){
        if(HelpMethods.CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.width, lvlData)){
                hitbox.y += airSpeed;
                airSpeed += Constants.GRAVITY ;
            }else{
                inAir=false;
                hitbox.y = HelpMethods.GetEntityYPosUnderRooforAboveFloor(hitbox, airSpeed);
                tileY = (int) (hitbox.y / Game.TILES_SIZE);
                
            }
    }
    
    protected void move(int[][] lvlData){
        float xSpeed = 0;                    
        if(walkDir== Constants.Direction.LFET)
                xSpeed = - walkSpeed;
        else
                xSpeed = walkSpeed; 
            
        if(HelpMethods.CanMoveHere(hitbox.x + xSpeed,hitbox.y, hitbox.width, hitbox.height, lvlData))
            if(HelpMethods.IsFloor(hitbox,xSpeed,lvlData)){
                hitbox.x +=xSpeed;
                return;
            }
        changeWalkDir();
        }
    
    protected void newState(int enemyState){
        state =enemyState;
        aniTick =0;
        aniIndex =0;
    }
    
    public void hurt(int amount) {
        currentHealth -= amount;
        if(currentHealth <=0)
            newState(Constants.EnemyConstants.DEAD);
        else
            newState(Constants.EnemyConstants.HIT);
        
    }
    
    protected void checkPlayerHit(Rectangle2D.Float attackBox,Player player) {
        if(attackBox.intersects(player.hitbox)){
            player.changeHealth(-EnemyConstants.GetEnemyDmg(enemyType));
            
        }
        attackChecked=true;
    }
    
    protected void turnTowardsPlayer(Player player){
        if(player.hitbox.x > this.hitbox.x)
            walkDir = Constants.Direction.RIGHT;
        else 
           walkDir = Constants.Direction.LFET; 
    }
    
    protected boolean canSeePlayer(int[][] lvlData,Player player){
        int playerTileY = (int) (player.getHitbox().y/Game.TILES_SIZE);
        if(playerTileY == tileY)
            if(isPlayerInRange(player)) {
                if(HelpMethods.IsSightClear(lvlData,hitbox,player.hitbox , tileY))
                    return true;
            }
        return false;
    }
    
    private boolean isPlayerInRange(Player player){
        int absValue = (int) Math.abs(player.hitbox.x - this.hitbox.x);
        return absValue <= attackDistance *5;
    }
    
    protected boolean isPlayerCloseForAttack(Player player){
         int absValue = (int) Math.abs(player.hitbox.x - this.hitbox.x);
        return absValue <= attackDistance ;
    }
    
    protected void updateAnimationTick(){
        aniTick++;
        if(aniTick >= Constants.ANI_SPEED){
            aniTick=0;
            aniIndex ++;
            if(aniIndex >= EnemyConstants.GetSpriteAmount(enemyType, state)){
                aniIndex=0;
                switch (state) {
                    case EnemyConstants.ATTACK:
                    case EnemyConstants.HIT:
                        state = EnemyConstants.IDLE;
                        break;
                    case EnemyConstants.DEAD:
                        active =false;
                        break;
                    default:
                        break;
                }
            }
        }
    }
    
    public void resetEnemy(){
        hitbox.x =x;
        hitbox.y =y;
        firstUpdate = true;
        currentHealth = maxHealth;
        newState(EnemyConstants.IDLE);
        active = true;
        airSpeed =0; 
    }    
    
    protected void changeWalkDir(){
        if(walkDir == Constants.Direction.LFET)
            walkDir = Constants.Direction.RIGHT;
        else
            walkDir = Constants.Direction.LFET;
    }
    
    
    
    public boolean isActive(){
        return active;
    }
    
    
}
