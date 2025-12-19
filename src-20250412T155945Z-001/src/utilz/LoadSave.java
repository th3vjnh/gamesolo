/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilz;

import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import javax.imageio.ImageIO;

/**
 *
 * @author vu
 */
public class LoadSave {
    public static final String PLAYER_ATLAS ="res/player_sprites.png";
    public static final String LEVEL_ATLAS ="res/outside_sprites.png";
    public static final String MENU_BUTTONS ="res/button_atlas.png";
    public static final String MENU_BACKGROUND ="res/menu_background.png";
    public static final String PAUSE_BACKGROUND ="res/pause_menu.png";
    public static final String SOUND_BUTTONS ="res/sound_button.png";
    public static final String URM_BUTTONS ="res/urm_buttons.png";
    public static final String VOLUME_BUTTONS ="res/volume_buttons.png";
    public static final String MENU_BACKGROUND_IMG ="res/background_menu.png";
    public static final String PLAYING_BACKGROUND_IMG ="res/playing_bg_img.png";
    public static final String BIG_CLOUDS ="res/big_clouds.png";
    public static final String SMALL_CLOUDS ="res/small_clouds.png";
    public static final String CRABBY_SPRITE ="res/crabby_sprite.png";
    public static final String STATUS_BAR ="res/health_power_bar.png";
    public static final String COMPLETED_IMG ="res/completed_sprite.png";
    public static final String DEADTH_SCREEEN ="res/death_screen.png";
    
    

    
    public static BufferedImage GetSpriteAtLas(String fileName){
        BufferedImage  img = null;
        InputStream is = LoadSave.class.getResourceAsStream("/"+fileName);
        try {
           img = ImageIO.read(is);      
        } catch (IOException ex) {  
        }finally{    
            try {
                is.close();
            } catch (IOException ex) {
         
            }
        }
        return img;
    }
    
    public static BufferedImage[] GetAllLevels() {
        URL url = LoadSave.class.getResource("/res/lvls");
        File file =null;
        try {
            file = new File(url.toURI());
        } catch (URISyntaxException ex) {
            
        }
        
        File[]  files = file.listFiles();
        
        BufferedImage[] imgs = new BufferedImage[files.length];
        
        for(int i=0;i<imgs.length;i++)
            try {
                imgs[i]= ImageIO.read(files[i]);
            } catch (IOException ex) {
         
            }
        
        return imgs;
    }
    
    
    
    
    
}
