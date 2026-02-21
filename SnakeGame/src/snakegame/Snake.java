/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snakegame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.util.LinkedList;
import javax.swing.ImageIcon;

public class Snake extends GameObject {
    private final LinkedList<Point> body = new LinkedList<>();
    private int dx = 1, dy = 0;
    private int nextDx = 1, nextDy = 0;
    private Image headImage;

    public Snake(Point startPos) {
        super(startPos, Color.GREEN);
        body.add(new Point(startPos));
        
        // Try to load the image
        try {
            // First attempt: Look inside the package folder
            java.net.URL imgURL = getClass().getResource("snake_head.png");
            if (imgURL != null) {
                headImage = new ImageIcon(imgURL).getImage();
            } else {
                // Second attempt: Look in the project root folder
                headImage = new ImageIcon("snake_head.png").getImage();
            }
        } catch (Exception e) {
            System.out.println("Image loading error: " + e.getMessage());
        }
    }

    public void setDirection(int nDx, int nDy) {
        this.nextDx = nDx;
        this.nextDy = nDy;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }
    public Point getHead() { return body.getFirst(); }
    public LinkedList<Point> getBody() { return body; }

   @Override
public void update() {
    dx = nextDx;
    dy = nextDy;
    
    // Calculate new position
    int newX = getHead().x + dx;
    int newY = getHead().y + dy;

    // WRAP AROUND LOGIC
    // We use 30 because that is your GRID size
    if (newX >= 30) newX = 0;
    else if (newX < 0) newX = 29;
    
    if (newY >= 30) newY = 0;
    else if (newY < 0) newY = 29;

    Point newHead = new Point(newX, newY);
    body.addFirst(newHead);
    setPosition(newHead); 
}

    public void move() {
        if (!body.isEmpty()) {
            body.removeLast();
        }
    }

    @Override
    public void draw(Graphics g, int tileSize) {
        for (int i = 0; i < body.size(); i++) {
            Point p = body.get(i);
            
            if (i == 0) {
                // If image is valid and loaded, draw it
                if (headImage != null && headImage.getWidth(null) > 0) {
                    drawRotatedHead(g, p, tileSize);
                } else {
                    // FALLBACK: Draw a white square if the image is missing
                    g.setColor(Color.WHITE);
                    g.fillRect(p.x * tileSize, p.y * tileSize, tileSize, tileSize);
                }
            } else {
                // Draw Body as green ovals
                g.setColor(getColor());
                g.fillOval(p.x * tileSize + 2, p.y * tileSize + 2, tileSize - 4, tileSize - 4);
            }
        }
    }

    private void drawRotatedHead(Graphics g, Point p, int tileSize) {
    Graphics2D g2d = (Graphics2D) g.create();
    
    // The "Bigger" factor
    int offset = 4; 
    int biggerSize = tileSize + (offset * 2);

    int centerX = p.x * tileSize + tileSize / 2;
    int centerY = p.y * tileSize + tileSize / 2;

    double angle = 0;
    if (dx == 1) angle = 0;
    else if (dx == -1) angle = Math.PI;
    else if (dy == -1) angle = -Math.PI / 2;
    else if (dy == 1) angle = Math.PI / 2;

    g2d.rotate(angle, centerX, centerY);
    
    // Draw centered at the tile but with the biggerSize
    g2d.drawImage(headImage, 
                  (p.x * tileSize) - offset, 
                  (p.y * tileSize) - offset, 
                  biggerSize, biggerSize, null);
                  
    g2d.dispose();
}
}