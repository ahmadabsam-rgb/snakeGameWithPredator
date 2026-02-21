/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
*/
package snakegame;

import java.awt.Color;
import java.awt.Graphics; // Ensure this import is here
import java.awt.Point;

public abstract class GameObject implements Drawable {
    private Point position;
    private Color color;

    public GameObject(Point position, Color color) {
        this.position = position;
        this.color = color;
    }

    public Point getPosition() { return position; }
    public void setPosition(Point position) { this.position = position; }
    public Color getColor() { return color; }

    public abstract void update();
    
    // This tells Java that every child (Snake, Fruit, Predator) 
    // MUST have a draw method.
    public abstract void draw(Graphics g, int tileSize); 
}