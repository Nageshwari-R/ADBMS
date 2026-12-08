package com.bddcms.ui;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;

import javax.swing.JPanel;

final class BloodBackdrop extends JPanel {
    BloodBackdrop(java.awt.LayoutManager layout) {
        super(layout);
        setOpaque(true);
        setBackground(UITheme.PALE);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setPaint(new GradientPaint(0, 0, new Color(255, 238, 238), getWidth(), getHeight(), new Color(255, 205, 210)));
        g.fillRect(0, 0, getWidth(), getHeight());

        drawDrop(g, 70, 100, 42, .26f);
        drawDrop(g, Math.max(170, getWidth() - 110), Math.max(90, getHeight() - 180), 30, .3f);
        drawDrop(g, Math.max(230, getWidth() - 250), 42, 18, .32f);
        if (getWidth() < 240) {
            drawCampIllustration(g, getWidth() / 2, Math.max(130, getHeight() - 175));
        }

        int size = Math.min(getWidth(), getHeight()) + 80;
        int x = getWidth() - size / 2;
        int y = -size / 5;

        Path2D drop = new Path2D.Double();
        drop.moveTo(x + size / 2.0, y);
        drop.curveTo(x + size * .18, y + size * .38, x + size * .18, y + size * .78, x + size / 2.0, y + size);
        drop.curveTo(x + size * .82, y + size * .78, x + size * .82, y + size * .38, x + size / 2.0, y);
        g.setComposite(AlphaComposite.SrcOver.derive(.58f));
        g.setPaint(new GradientPaint(x, y, UITheme.BLOOD_RED, x + size, y + size, UITheme.BLOOD_RED_DARK));
        g.fill(drop);

        g.setComposite(AlphaComposite.SrcOver.derive(.32f));
        g.setColor(UITheme.WHITE);
        g.fillOval(x + size / 3, y + size / 4, Math.max(10, size / 16), Math.max(18, size / 9));

        g.setComposite(AlphaComposite.SrcOver.derive(.7f));
        g.setColor(UITheme.WHITE);
        int cross = Math.max(34, size / 8);
        int crossX = x + size / 2 - cross / 2;
        int crossY = y + size / 2 - cross / 2;
        g.fillRoundRect(crossX + cross / 3, crossY, cross / 3, cross, 8, 8);
        g.fillRoundRect(crossX, crossY + cross / 3, cross, cross / 3, 8, 8);

        g.setComposite(AlphaComposite.SrcOver.derive(.16f));
        g.setColor(UITheme.BLOOD_RED);
        g.fill(new Ellipse2D.Double(24, getHeight() - 54, 18, 18));
        g.setStroke(new BasicStroke(2f));
        g.drawLine(50, getHeight() - 45, 150, getHeight() - 45);
        g.dispose();
    }

    private void drawDrop(Graphics2D g, int centerX, int topY, int dropSize, float opacity) {
        Path2D smallDrop = new Path2D.Double();
        smallDrop.moveTo(centerX, topY);
        smallDrop.curveTo(centerX - dropSize, topY + dropSize, centerX - dropSize, topY + dropSize * 2, centerX,
                topY + dropSize * 2.4);
        smallDrop.curveTo(centerX + dropSize, topY + dropSize * 2, centerX + dropSize, topY + dropSize, centerX, topY);
        g.setComposite(AlphaComposite.SrcOver.derive(opacity));
        g.setPaint(new GradientPaint(centerX - dropSize, topY, UITheme.BLOOD_RED, centerX + dropSize,
                topY + dropSize * 2, UITheme.BLOOD_RED_DARK));
        g.fill(smallDrop);
    }

    private void drawCampIllustration(Graphics2D g, int centerX, int baseY) {
        int tentWidth = Math.min(116, getWidth() - 20);
        int tentLeft = centerX - tentWidth / 2;
        int tentTop = baseY - 72;

        g.setComposite(AlphaComposite.SrcOver.derive(.9f));
        g.setColor(UITheme.BLOOD_RED_DARK);
        Path2D tent = new Path2D.Double();
        tent.moveTo(centerX, tentTop);
        tent.lineTo(tentLeft, baseY);
        tent.lineTo(tentLeft + tentWidth, baseY);
        tent.closePath();
        g.fill(tent);

        g.setColor(UITheme.BLOOD_RED);
        g.fillRect(tentLeft + 10, baseY - 4, tentWidth - 20, 8);
        g.setColor(UITheme.WHITE);
        g.fillRoundRect(centerX - 7, tentTop + 25, 14, 38, 5, 5);
        g.fillRoundRect(centerX - 19, tentTop + 37, 38, 14, 5, 5);

        g.setColor(new Color(92, 12, 28, 210));
        g.fillRoundRect(centerX - 43, baseY + 8, 86, 8, 4, 4);
        g.fillRect(centerX - 35, baseY + 16, 6, 22);
        g.fillRect(centerX + 29, baseY + 16, 6, 22);

        g.setColor(UITheme.WHITE);
        g.fillRoundRect(centerX + 18, baseY + 20, 16, 22, 4, 4);
        g.setColor(UITheme.BLOOD_RED);
        g.fillOval(centerX + 23, baseY + 25, 6, 10);
        g.setComposite(AlphaComposite.SrcOver.derive(.65f));
        g.setColor(UITheme.NAVY);
        g.setFont(new Font("Segoe UI", Font.BOLD, 10));
        g.drawString("BLOOD CAMP", Math.max(2, centerX - 35), baseY + 58);
    }
}