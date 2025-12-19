/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import main.Game;

/**
 *
 * @author vu
 */
public abstract class Entity {
    protected float x , y;
    protected int width, height;
    protected Rectangle2D.Float hitbox;
    protected int aniTick,aniIndex;
    protected int state;
    protected  float airSpeed;
    protected boolean inAir=false;
    protected int maxHealth ;
    protected int currentHealth;
    protected Rectangle2D.Float attackBox;
    protected float walkSpeed;
    
     public  Entity(float x,float y,int width,int height){
         this.x=x;
         this.y=y;
         this.height=height;
         this.width=width;
         
        
     }

    protected void drawHitbox(Graphics g , int xLvlOffset){
       g.setColor(Color.red);
       g.drawRect( (int)(hitbox.x - xLvlOffset),(int) hitbox.y,(int) hitbox.width,(int) hitbox.height);
    }
    
    protected void initHitbox(int width,int height) {
        hitbox = new Rectangle2D.Float(x,y, width, height);
    }
    
    protected void drawAttackBox(Graphics g , int xLvlOffset) {
        g.setColor(Color.red);
        g.drawRect((int)attackBox.x - xLvlOffset,(int) attackBox.y,(int) attackBox.width,(int) attackBox.height);
    }
    
    public Rectangle2D.Float getHitbox(){
        return hitbox;
    }
    
    protected int getState(){
        return state;
    }
    public int getAniIndex(){
        return aniIndex;
    }
    
}
