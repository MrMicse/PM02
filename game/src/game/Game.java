/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package game;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Graphics;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;

/* @author Стучебрюхов Никита */
//Космонавт летает
public class Game extends JFrame {
    
    private static Game game_game;
    private static long last_frame_time;
    private static Image cosmo;
    private static Image fon;
    private static float drop_left = 100; //100
    private static float drop_top = 330; //330
    private static float drop_v = 200; //200
    private static int score = 0;
    
    public static void main(String[] args) throws IOException {
        fon = ImageIO.read(Game.class.getResourceAsStream("fon.jpg"));
        cosmo = ImageIO.read(Game.class.getResourceAsStream("cosmo.png"));
        game_game = new Game();
        game_game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_game.setLocation(200, 50);
        game_game.setSize(900, 600);
        game_game.setResizable(false);
        last_frame_time = System.nanoTime();
        GameField game_field = new GameField();
        game_game.add(game_field);
        game_field.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mousePressed(java.awt.event.MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        
        int panelWidth = game_field.getWidth();
        int panelHeight = game_field.getHeight();
        double fonAspectRatio = 640.0 / 360.0;
        int fonHeight = panelHeight - 50;
        int fonWidth = (int) (fonHeight * fonAspectRatio);
        if (fonWidth > panelWidth - 50) {
            fonWidth = panelWidth - 50;
            fonHeight = (int) (fonWidth / fonAspectRatio);
        }
        double scale = fonWidth / 640.0;
        int cosmoWidth = (int) (200 * scale);
        int cosmoHeight = (int) (66 * scale);
        
        float drop_right = drop_left + cosmoWidth;
        float drop_bottom = drop_top + cosmoHeight;
        boolean is_drop = x >= drop_left && x <= drop_right && y >= drop_top && y <= drop_bottom;
        
        if (is_drop) {
            drop_top = -100;
            drop_left = (int) (Math.random() * (game_field.getWidth() - cosmoWidth));
            drop_v = drop_v + 10;
            score++;
            game_game.setTitle("Score: " + score);
        }
        }
    });
        game_game.setVisible(true);
    }
    private static void onRepaint(Graphics g, int panelWidth, int panelHeight){

           long current_time = System.nanoTime();
           float delt_time = (current_time - last_frame_time) * 0.000000001f;
           last_frame_time = current_time;

           drop_top = drop_top + drop_v * delt_time;

           double fonAspectRatio = 640.0 / 360.0;

           int fonHeight = panelHeight - 50;
           int fonWidth = (int) (fonHeight * fonAspectRatio);

           if (fonWidth > panelWidth - 50) {
           fonWidth = panelWidth - 50;
           fonHeight = (int) (fonWidth / fonAspectRatio);
           }

           int fonX = (panelWidth - fonWidth) / 2;
           int fonY = (panelHeight - fonHeight) / 2;

           g.drawImage(fon, fonX, fonY, fonWidth, fonHeight, null);

           double scale = fonWidth / 640.0;
           int cosmoWidth = (int) (200 * scale);
           int cosmoHeight = (int) (66 * scale);

           int cosmoX = (int)drop_left;
           int cosmoY = (int)drop_top;

           g.drawImage(cosmo, cosmoX, cosmoY, cosmoWidth, cosmoHeight, null);

           if(drop_top > panelHeight) {
               drop_top = -100;
               drop_left = (int) (Math.random() * (panelWidth - cosmoWidth)); 
           }
       }

       public static class GameField extends JPanel{

           @Override
           protected void paintComponent(Graphics g){

               super.paintComponent(g);
               onRepaint(g, getWidth(), getHeight());
               repaint();
           }
       }
   }