import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.util.Timer;
import java.util.TimerTask;

public class Calculator extends JFrame implements ActionListener {

    JTextField display;
    JPanel panel;
    AnimatedButton[] btn;

    String[] labels = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", ".", "=", "+"
    };

    double num1 = 0, num2 = 0, result = 0;
    char operator;

    public Calculator() {

        setTitle("Hitesh Premium Animated Calculator");
        setSize(420, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        GradientPanel bg = new GradientPanel();
        bg.setLayout(new BorderLayout());
        add(bg);

        display = new JTextField();
        display.setFont(new Font("Poppins", Font.BOLD, 36));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setOpaque(false);
        display.setForeground(Color.WHITE);
        display.setBorder(new EmptyBorder(30, 20, 20, 20));

        bg.add(display, BorderLayout.NORTH);

        panel = new JPanel(new GridLayout(4, 4, 18, 18));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setOpaque(false);
        bg.add(panel, BorderLayout.CENTER);

        btn = new AnimatedButton[labels.length];
        for (int i = 0; i < labels.length; i++) {
            btn[i] = new AnimatedButton(labels[i]);
            btn[i].addActionListener(this);
            panel.add(btn[i]);
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        try {

            if (input.matches("[0-9.]")) {
                display.setText(display.getText() + input);
            }

            else if (input.equals("/") || input.equals("*") || input.equals("+") || input.equals("-")) {
                num1 = Double.parseDouble(display.getText());
                operator = input.charAt(0);
                display.setText("");
            }

            else if (input.equals("=")) {
                num2 = Double.parseDouble(display.getText());

                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': result = num1 / num2; break;
                }

                display.setText(String.valueOf(result));
            }

        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}

class AnimatedButton extends JButton {

    private float glow = 0f;
    private boolean hover = false;

    public AnimatedButton(String text) {
        super(text);
        setFont(new Font("Poppins", Font.BOLD, 24));
        setFocusPainted(false);
        setContentAreaFilled(false);
        setForeground(Color.WHITE);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                hover = true;
                animateGlow();
            }
            public void mouseExited(MouseEvent e) {
                hover = false;
                animateGlow();
            }
        });
    }

    private void animateGlow() {
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                if (hover && glow < 15f) glow += 1f;
                if (!hover && glow > 0f) glow -= 1f;

                if ((!hover && glow <= 0) || (hover && glow >= 15)) cancel();

                repaint();
            }
        }, 0, 20);
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(0, 150, 255, (int) glow * 10));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

        g2.setColor(new Color(30, 30, 30));
        g2.fillRoundRect(4, 4, getWidth() - 8, getHeight() - 8, 20, 20);

        g2.setColor(Color.WHITE);
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getAscent()) / 2 - 4;
        g2.drawString(getText(), x, y);

        g2.dispose();
    }
}

class GradientPanel extends JPanel {
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        GradientPaint gp = new GradientPaint(
            0, 0, new Color(40, 40, 70),
            getWidth(), getHeight(), new Color(0, 120, 255)
        );
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
