/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snakegame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import javax.swing.ImageIcon;

public class Predator extends GameObject {
    private int moveDelay = 0;
    private Image predatorImage;

    public Predator(int gridLimit) {
        // Initialize at a random position
        super(new Point(new java.util.Random().nextInt(gridLimit > 0 ? gridLimit : 30), 
                        new java.util.Random().nextInt(gridLimit > 0 ? gridLimit : 30)), 
              Color.MAGENTA);
        
        try {
            java.net.URL imgURL = getClass().getResource("/predator.png");
            if (imgURL == null) {
                imgURL = getClass().getResource("predator.png");
            }
            if (imgURL != null) {
                predatorImage = new ImageIcon(imgURL).getImage();
            }
        } catch (Exception e) {
            System.out.println("Error loading predator image: " + e.getMessage());
        }
    }

    // New update method that follows the player
    public void update(Snake player) {
        moveDelay++;
        // Move every 4th tick. Change 4 to 2 to make it much faster/harder!
        if (moveDelay % 4 == 0) {
            Point head = player.getHead();
            int curX = getPosition().x;
            int curY = getPosition().y;

            // Move X coordinate towards player
            if (curX < head.x) curX++;
            else if (curX > head.x) curX--;

            // Move Y coordinate towards player
            if (curY < head.y) curY++;
            else if (curY > head.y) curY--;

            getPosition().setLocation(curX, curY);
        }
    }

    @Override
    public void update() {
        // Required by GameObject, but we use the update(Snake player) instead
    }

    @Override
    public void draw(Graphics g, int tileSize) {
        Point pos = getPosition();
        int offset = 4; 
        int biggerSize = tileSize + (offset * 2);

        if (predatorImage != null && predatorImage.getWidth(null) > 0) {
            g.drawImage(predatorImage, (pos.x * tileSize) - offset, (pos.y * tileSize) - offset, biggerSize, biggerSize, null);
        } else {
            g.setColor(getColor());
            g.fillOval(pos.x * tileSize, pos.y * tileSize, tileSize, tileSize);
        }
    }
}