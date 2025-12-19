/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamestates;

import java.awt.event.MouseEvent;
import main.Game;
import ui.MenuButton;

/**
 *
 * @author vu
 */
public class State {
    
    protected Game game;
    public State(Game game){
        this.game=game;
    }
    public Game getGame(){
        return this.game;
    }
    public  boolean  isIn(MouseEvent e , MenuButton mb){
        return  mb.getBounds().contains(e.getX(),e.getY());
    }
}
