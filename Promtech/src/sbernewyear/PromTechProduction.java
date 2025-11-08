/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sbernewyear;

//@author Стучебрюхов Никита
//Предметная область: Производственная компания: управление производством, складом, персоналом, финансами. 

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Color;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class SberNewYear extends JFrame {

    private static SberNewYear game_window;
    private static Image sber_bg;
    private static Image sber_snowflake;
    
    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 578;
    
    private static final int SNOWFLAKES_COUNT = 40;
    private static float[] snow_x = new float[SNOWFLAKES_COUNT];
    private static float[] snow_y = new float[SNOWFLAKES_COUNT];
    private static float[] snow_speed = new float[SNOWFLAKES_COUNT];
    private static float[] snow_size = new float[SNOWFLAKES_COUNT];
    private static float[] snow_sway = new float[SNOWFLAKES_COUNT];
    
    private static List<ChristmasLight> christmasLights = new ArrayList<>();
    private static final int LIGHTS_COUNT = 80;
    
    private static long last_frame_time;

    public static void main(String[] args) throws IOException {
        sber_bg = ImageIO.read(SberNewYear.class.getResourceAsStream("sber_bg.png"));
        sber_snowflake = ImageIO.read(SberNewYear.class.getResourceAsStream("sber_snowflake.png"));
        
        game_window = new SberNewYear();
        game_window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_window.setTitle("Сбербанк - Новогодний снегопад");
        game_window.setLocation(100, 50);
        game_window.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        game_window.setResizable(false);
        last_frame_time = System.nanoTime();
        
        GameField game_field = new GameField();
        game_window.add(game_field);
        
        initializeSnowflakes();
        initializeChristmasLights();
        game_window.setVisible(true);
    }

    private static void initializeSnowflakes() {
        for (int i = 0; i < SNOWFLAKES_COUNT; i++) {
            snow_x[i] = (float)(Math.random() * WINDOW_WIDTH);
            snow_y[i] = (float)(-50 - Math.random() * 200);
            snow_speed[i] = (float)(30 + Math.random() * 50);
            snow_size[i] = (float)(0.3 + Math.random() * 0.7);
            snow_sway[i] = (float)(Math.random() * Math.PI * 2);
        }
    }

    private static void initializeChristmasLights() {
        for (int i = 0; i < LIGHTS_COUNT; i++) {
            int x, y;
            if (i < 20) {
                // Верхняя часть елки
                x = (int)(800 + (Math.random() - 0.5) * 100);
                y = (int)(100 + Math.random() * 50);
            } else if (i < 40) {
                // Средняя часть елки
                x = (int)(830 + (Math.random() - 0.5) * 200);
                y = (int)(200 + Math.random() * 50);
            } else if (i < 60) {
                // Нижняя средняя часть
                x = (int)(810 + (Math.random() - 0.5) * 300);
                y = (int)(250 + Math.random() * 50);
            } else {
                // Нижняя часть елки
                x = (int)(810 + (Math.random() - 0.5) * 400);
                y = (int)(340 + Math.random() * 50);
            }
            
            Color color = getRandomChristmasColor();
            float blinkSpeed = (float)(0.5 + Math.random() * 2.0);
            christmasLights.add(new ChristmasLight(x, y, color, blinkSpeed));
        }
    }

    private static Color getRandomChristmasColor() {
        Color[] colors = {
            Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, 
            Color.MAGENTA, Color.CYAN, Color.ORANGE, Color.PINK,
            Color.WHITE
        };
        return colors[(int)(Math.random() * colors.length)];
    }

    private static void onRepaint(Graphics g) {
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;

        g.drawImage(sber_bg, 0, 0, WINDOW_WIDTH, WINDOW_HEIGHT, null);
        
        for (ChristmasLight light : christmasLights) {
            light.update(delta_time);
            light.draw(g);
        }
        
        for (int i = 0; i < SNOWFLAKES_COUNT; i++) {
            snow_y[i] += snow_speed[i] * delta_time;
            snow_sway[i] += 2 * delta_time;
            float swayOffset = (float)(Math.sin(snow_sway[i]) * 30);
            
            if (snow_y[i] > WINDOW_HEIGHT) {
                snow_y[i] = -50;
                snow_x[i] = (float)(Math.random() * WINDOW_WIDTH);
            }
            
            int flakeSize = (int)(25 * snow_size[i]);
            int drawX = (int)(snow_x[i] + swayOffset);
            int drawY = (int)snow_y[i];
            
            g.drawImage(sber_snowflake, drawX, drawY, flakeSize, flakeSize, null);
        }
    }

    public static class GameField extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            onRepaint(g);
            repaint();
        }
    }

    static class ChristmasLight {
        int x, y;
        Color color;
        float blinkSpeed;
        float blinkTimer;
        boolean isOn;
        int size;

        public ChristmasLight(int x, int y, Color color, float blinkSpeed) {
            this.x = x;
            this.y = y;
            this.color = color;
            this.blinkSpeed = blinkSpeed;
            this.blinkTimer = (float)(Math.random() * Math.PI * 2);
            this.isOn = true;
            this.size = (int)(4 + Math.random() * 6);
        }

        public void update(float deltaTime) {
            blinkTimer += blinkSpeed * deltaTime;
            isOn = Math.sin(blinkTimer) > 0;
        }

        public void draw(Graphics g) {
            if (isOn) {
                g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 80));
                g.fillOval(x - 4, y - 4, size + 8, size + 8);
                
                g.setColor(color);
                g.fillOval(x, y, size, size);
                
                g.setColor(Color.WHITE);
                g.fillOval(x + 1, y + 1, size / 2, size / 2);
            }
        }
    }
}