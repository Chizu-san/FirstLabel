import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Изменение шрифта надписи");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);

        // Надпись
        JLabel label = new JLabel("Моя первая надпись!", SwingConstants.CENTER);
        Font font = new Font("Serif", Font.ITALIC, 50);
        label.setFont(font);

        // Слайдер от 5 до 100
        JSlider slider = new JSlider(JSlider.HORIZONTAL, 5, 100, 50);
        slider.setMajorTickSpacing(10);
        slider.setMinorTickSpacing(5);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);

        // Слушатель изменения слайдера
        slider.addChangeListener(e -> {
            int size = slider.getValue();
            label.setFont(new Font("Serif", Font.ITALIC, size));
        });

        // Панель с надписью
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(label, BorderLayout.CENTER);

        // Главная панель
        frame.setLayout(new BorderLayout());
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(slider, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
