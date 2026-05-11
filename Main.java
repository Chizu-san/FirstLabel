import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Моя первая программа");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null); // окно по центру

        JLabel label = new JLabel("Моя первая надпись!", SwingConstants.CENTER);
        
        // Шрифт: курсив, размер 50
        Font font = new Font("Serif", Font.ITALIC, 50);
        label.setFont(font);
        
        frame.add(label, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
