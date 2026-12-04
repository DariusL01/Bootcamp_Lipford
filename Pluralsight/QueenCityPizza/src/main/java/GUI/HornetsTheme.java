package GUI;

import javax.swing.*;
import java.awt.*;

public class HornetsTheme {
    public static final Color PURPLE = new Color(29, 17, 96);
    public static final Color TEAL = new Color(0, 120, 140);
    public static final Color SILVER = new Color(161, 161, 164);
    public static final Color LIGHT = new Color(238, 247, 249);

    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 34);
    public static final Font HEADER_FONT = new Font("SansSerif", Font.BOLD, 20);
    public static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 16);
    public static final Font RECEIPT_FONT = new Font("Monospaced", Font.PLAIN, 14);

    public static JButton createButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(background);

        // Light backgrounds (like silver) get purple text, dark ones get white
        double brightness = 0.299 * background.getRed()
                + 0.587 * background.getGreen()
                + 0.114 * background.getBlue();
        button.setForeground(brightness > 150 ? PURPLE : Color.WHITE);

        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(220, 45));
        return button;
    }

    public static JLabel createLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }
}