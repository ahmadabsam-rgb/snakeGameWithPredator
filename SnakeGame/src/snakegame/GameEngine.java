/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snakegame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.*;
import java.util.Collections;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GameEngine extends JPanel implements ActionListener {
    private final int TILE = 30, GRID = 30;
    private Snake player;
    private Fruit frutto;
    private Predator nemico;
    private boolean gameOver = false;

    public GameEngine() {
        setPreferredSize(new Dimension(TILE * GRID, TILE * GRID));
        setBackground(Color.BLACK);
        setFocusable(true);

        player = new Snake(new Point(10, 10));
        frutto = new Fruit(GRID);
        nemico = new Predator(GRID);

        new Timer(140, this).start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int k = e.getKeyCode();
                if (k == KeyEvent.VK_UP && player.getDy() == 0) player.setDirection(0, -1);
                if (k == KeyEvent.VK_DOWN && player.getDy() == 0) player.setDirection(0, 1);
                if (k == KeyEvent.VK_LEFT && player.getDx() == 0) player.setDirection(-1, 0);
                if (k == KeyEvent.VK_RIGHT && player.getDx() == 0) player.setDirection(1, 0);
            }
        });   
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        player.update();
        
        // FIX: Pass the player to the predator so it can chase!
        nemico.update(player); 

        Point head = player.getHead();
        Point predatorPos = nemico.getPosition();

        // Collision Logic with Predator
        if (head.equals(predatorPos)) {
            gameOver = true;
        }
        for (Point p : player.getBody()) {
            if (p.equals(predatorPos)) {
                gameOver = true;
                break;
            }
        }

        // Self-collision and Fruit logic
        if (Collections.frequency(player.getBody(), head) > 1) {
            gameOver = true;
        } else {
            if (head.equals(frutto.getPosition())) {
                frutto.respawn(GRID);
            } else {
                player.move();
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", (TILE * GRID) / 4, (TILE * GRID) / 2);
            return;
        }

        if (frutto != null) frutto.draw(g, TILE);
        if (player != null) player.draw(g, TILE);
        if (nemico != null) nemico.draw(g, TILE);
    }
}