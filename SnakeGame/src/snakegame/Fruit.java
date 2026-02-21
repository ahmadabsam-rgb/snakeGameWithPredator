/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snakegame;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.Color;
import java.awt.Image;
import java.util.Random;
import javax.swing.ImageIcon;

class Fruit extends GameObject {
    private Image fruitImage;

    public Fruit(int gridLimit) {
        // Initialize with a random position and Red as a fallback color
        super(new Point(new Random().nextInt(gridLimit), new Random().nextInt(gridLimit)), Color.RED);
        
        // Load the image from the src/classpath
        try {
            // Since it's in 'src', it might be at the root "/" or inside "snakegame/"
            java.net.URL imgURL = getClass().getResource("/fruit.png"); 
            if (imgURL == null) {
                // Fallback attempt if the first path fails
                imgURL = getClass().getResource("fruit.png");
            }

            if (imgURL != null) {
                fruitImage = new ImageIcon(imgURL).getImage();
            }
        } catch (Exception e) {
            System.out.println("Error loading fruit image: " + e.getMessage());
        }
    }

    @Override
    public void update() {
        // The fruit remains stationary
    }

    public void respawn(int gridLimit) {
        getPosition().setLocation(new Random().nextInt(gridLimit), new Random().nextInt(gridLimit));
    }

   @Override
public void draw(Graphics g, int tileSize) {
    Point pos = getPosition();
    int offset = 5; // How much "bigger" the fruit should be
    int biggerSize = tileSize + (offset * 2);

    if (fruitImage != null && fruitImage.getWidth(null) > 0) {
        // Draw image expanded outwards from the center
        g.drawImage(fruitImage, 
                      (pos.x * tileSize) - offset, 
                      (pos.y * tileSize) - offset, 
                      biggerSize, biggerSize, null);
    } else {
        // Fallback: Red circle (also bigger)
        g.setColor(getColor());
        g.fillOval((pos.x * tileSize) - 2, (pos.y * tileSize) - 2, tileSize + 4, tileSize + 4);
    }
}
}