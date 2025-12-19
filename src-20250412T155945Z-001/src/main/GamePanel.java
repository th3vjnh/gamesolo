/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import input.KeyboardInput;
import input.MouseInput;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author vu
 */
public class GamePanel extends JPanel {
    private MouseInput mouseInputs;
    private Game game;
    public GamePanel(Game game) {
        this.game=game;
        mouseInputs = new MouseInput(this);
        this.setFocusable(true);
        this.addKeyListener(new KeyboardInput(this));
        this.addMouseListener(mouseInputs);
        this.addMouseMotionListener(mouseInputs);
        this.setPanelSize();
        
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        game.render(g);
        
    }

    private void setPanelSize() {
        this.setPreferredSize(new Dimension(Game.GAME_WIDTH,Game.GAME_HEIGHT ));
    }

    
    public Game getGame(){
        return this.game;
    }
   
}
