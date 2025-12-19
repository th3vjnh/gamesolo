
package entities;

import gamestates.Playing;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import main.Game;
import utilz.Constants;
import static utilz.Constants.ANI_SPEED;
import static utilz.Constants.EnemyConstants.DEAD;
import utilz.Constants.PlayerConstants;
import static utilz.Constants.PlayerConstants.ATTACK;
import utilz.HelpMethods;
import utilz.LoadSave;

/**
 *
 * @author vu
 */
public class Player extends Entity {

    private BufferedImage[][] animations;
    
    private boolean moving=false,attacking=false;
    private boolean left,right,jump;
    private int[][] lvlData;
    private float xDrawOffset =21 * Game.SCALE;
    private float yDrawOffset =4 * Game.SCALE;
    private boolean attackChecked = false;
    
    /////
    private float jumpSpeed =-2.25f*Game.SCALE;
    private float fallSpeedAfterCollision =0.5f * Game.SCALE;
    
    ///
    
    private BufferedImage statusBarImg;
    private int statusBarWidth =(int)(192 * Game.SCALE);
    private int statusBarHeight =(int)(58 * Game.SCALE);
    private int statusBarX =(int)(10*Game.SCALE);
    private int statusBarY =(int)(10*Game.SCALE);
    
    private int healBarWidth =(int) (150 * Game.SCALE);
    private int healBarHeight =(int) (4 * Game.SCALE);
    private int healBarXStart =(int) (34 * Game.SCALE);
    private int healBarYStart =(int) (14 * Game.SCALE);
    
    
    private int healthWidth = healBarWidth;
    
    
    private int flipX=0;
    private int flipW= 1;
    private Playing playing;
    
    
    public Player(float x, float y,int width,int height ,Playing playing) {
        super(x, y,width,height);
        this.loadAnimation();
        this.playing = playing;
        this.state = Constants.PlayerConstants.IDLE;
        this.maxHealth =100;
        this.walkSpeed = 1.0f * Game.SCALE;
        this.currentHealth = maxHealth;
        super.initHitbox((int)(20*Game.SCALE),(int)(27*Game.SCALE));
        this.initAttackBox();
    }
    
    private void loadAnimation() {      
        statusBarImg = LoadSave.GetSpriteAtLas(LoadSave.STATUS_BAR);
        BufferedImage  img =LoadSave.GetSpriteAtLas(LoadSave.PLAYER_ATLAS);
                
        this.animations = new BufferedImage[7][8];
        for(int j=0;j<animations.length;j++){
         for(int i=0;i<animations[j].length;i++){
            animations[j][i] = img.getSubimage(i*64,j*40, 64,40);
            }
        }
    }
    
    private void initAttackBox() {
        attackBox = new Rectangle2D.Float(x, y,(int)(20*Game.SCALE), (int)(20 * Game.SCALE));
    }
    
    private void updateHealthBar(){
        healthWidth = (int)((currentHealth /(float) maxHealth ) * healBarWidth);
    }
    
    private void drawUI(Graphics g) {
        g.drawImage(statusBarImg, statusBarX, statusBarY, statusBarWidth, statusBarHeight, null);
        
        g.setColor(Color.red);
        g.fillRect(healBarXStart + statusBarX, healBarYStart + statusBarY, healthWidth, healBarHeight);
    }
    
    public void render(Graphics g, int lvlOffset ){
        drawUI(g);
        
        g.drawImage(animations[state][aniIndex]
                ,(int)(hitbox.x-xDrawOffset) - lvlOffset + flipX,
                  (int)(hitbox.y-yDrawOffset),width * flipW,height,
                  null);
        
    }
 
    private void updateAttackBar() {
        if(this.right) {
            attackBox.x = hitbox.x + hitbox.width + (int)(Game.SCALE * 10);
        }else if(this.left) {
            attackBox.x = hitbox.x - hitbox.width - (int)(Game.SCALE * 10);
        }
        attackBox.y  = hitbox.y + (int)(10 * Game.SCALE);
    }
    
    public void update(){
        this.updateHealthBar();
        if(currentHealth <=0) {
            if(state!=PlayerConstants.DEAD){
                state = PlayerConstants.DEAD;
                this.resetAniTick();
                playing.setPlayerDying(true);
            }else if(aniIndex == PlayerConstants.GetSpriteAmount(DEAD)-1 && aniTick >= ANI_SPEED -1) {
                playing.setGameOver(true);
            }
            else 
                updateAnimationTick();
            return;
        }
        updateAttackBar();
        updatePos();
        if(attacking)
            checkAttack();
        
        updateAnimationTick();
        setAnimation();
        
    }
    private void updateAnimationTick() {
        aniTick++;
        if(aniTick>=Constants.ANI_SPEED){
            aniTick=0;
            aniIndex++;
            if(aniIndex>=Constants.PlayerConstants.GetSpriteAmount(state)){
                aniIndex=0;
                attacking = false;
                moving=false;
                attackChecked=false;
                
                
            }
        }
    }

    private void setAnimation() {
        int startAni = state;
        
        if(moving)
            state=Constants.PlayerConstants.RUNNING;
        else if(startAni==PlayerConstants.DEAD){
            return;
        }
        else  
            state=Constants.PlayerConstants.IDLE;
        if(inAir){
            if(airSpeed<0)
                state =Constants.PlayerConstants.JUMP;
            else state = Constants.PlayerConstants.FALLING;
        }
        if(attacking){
            state=ATTACK;
        }
        
        if(startAni != state){
            resetAniTick();
        }
    }
    
    private void checkAttack() {
        if(attackChecked || this.aniIndex!=1) 
            return;
        this.playing.checkEnemyHit(attackBox);
        attackChecked = true;
        
    }
    
      
    public void loadLvlData(int[][] lvlData){
        this.lvlData=lvlData;
        if(!HelpMethods.IsEntityOnFloor(hitbox,lvlData)){
            inAir=true;
        }
    }
       

    private void updatePos() {
        moving=false;
        if(jump)
            jump();
        if(!inAir)
            if((!left&&!right) || (left&&right))
                return;
        
       float xSpeed=0;
       
       if(left){
           xSpeed-=walkSpeed;  
           flipX = width;
           flipW = -1;
       }
       
       if(right){
           xSpeed=walkSpeed;
           flipX=0;
           flipW =1;
       }
       if(!inAir)  //Xet trong luc 
           if(!HelpMethods.IsEntityOnFloor(hitbox,lvlData))
               inAir=true;
       if(inAir){
           if(HelpMethods.CanMoveHere(hitbox.x, hitbox.y+airSpeed, hitbox.width, hitbox.height, lvlData)){
               hitbox.y+=airSpeed;
               airSpeed+=Constants.GRAVITY;
               updateXPos(xSpeed);
           }
           else{
              hitbox.y= HelpMethods.GetEntityYPosUnderRooforAboveFloor(hitbox,airSpeed);
              if(airSpeed>0)
                  resetInAir();
              else 
                  airSpeed =fallSpeedAfterCollision;
              updateXPos(xSpeed);
           }
       }else {
           updateXPos(xSpeed);
       }
       moving=true;
    }

    public void jump(){
        if(inAir)
            return;
        inAir=true;
        airSpeed = jumpSpeed;
    }
    
    public void resetInAir(){
        inAir=false;
        airSpeed=0;
    }
    
     private void updateXPos(float xSpeed) {
            if(HelpMethods.CanMoveHere(hitbox.x+xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData))
                hitbox.x+=xSpeed;
            else
               hitbox.x= HelpMethods.GetEntityXPosNextToWall(hitbox,xSpeed);         
         
    }
     
    public void changeHealth(int value) {
        currentHealth += value;
        if(currentHealth < 0){
            currentHealth =0;
            
        }else if(currentHealth > maxHealth)
            currentHealth = maxHealth;
    }
        
    
    public void setAttacking(boolean attacking){
        this.attacking=attacking;
    }
    public void setLeft(boolean left) {
        this.left = left;
    }


    public void setRight(boolean right) {
        this.right = right;
    }


    public void setJump(boolean jump){
        this.jump=jump;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isRight() {
        return right;
    }

    

    public void resetDirBooleans() {
        left =false;
        right=false;

    }

    private void resetAniTick() {
        aniTick=0;
        aniIndex=0;
    }

    public void resetAll() {
        resetDirBooleans();
        inAir=false;
        attacking=false;
        moving = false;
        state = PlayerConstants.IDLE;
        currentHealth = maxHealth;
        
        hitbox.x=x;
        hitbox.y=y;
        
        if(!HelpMethods.IsEntityOnFloor(hitbox,lvlData))
            inAir=true;
        
    }

    
}
