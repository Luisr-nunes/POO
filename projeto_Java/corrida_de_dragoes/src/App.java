import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class App {
    private static final Color BACKGROUND = new Color(16, 24, 39);
    private static final Color PANEL = new Color(30, 41, 59);
    private static final Color MUTED = new Color(148, 163, 184);
    private static final Color[] DRAGON_COLORS = {
        new Color(239, 68, 68),
        new Color(59, 130, 246),
        new Color(34, 197, 94)
    };
    private static final String[] DRAGON_NAMES = {
        "Dragão Vermelho", "Dragão Azul", "Dragão Verde"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Corrida dos Dragões®");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(760, 520));
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new java.awt.BorderLayout(0, 18));
        root.setBackground(BACKGROUND);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel("CORRIDA DOS DRAGÕES®", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));

        JLabel subtitle = new JLabel("Três dragões, 100 metros e uma linha de chegada.", SwingConstants.CENTER);
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel heading = new JPanel(new java.awt.BorderLayout(0, 6));
        heading.setOpaque(false);
        heading.add(title, java.awt.BorderLayout.NORTH);
        heading.add(subtitle, java.awt.BorderLayout.SOUTH);

        RacePanel racePanel = new RacePanel();
        JLabel status = new JLabel("Pronto para a largada!", SwingConstants.CENTER);
        status.setForeground(Color.WHITE);
        status.setFont(new Font("SansSerif", Font.BOLD, 15));

        JButton startButton = new JButton("Iniciar corrida");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        startButton.setFocusPainted(false);
        startButton.addActionListener(event -> {
            racePanel.resetRace();
            status.setText("Corrida em andamento...");
            startButton.setEnabled(false);
            startButton.setText("Correndo...");
            startRace(racePanel, status, startButton);
        });

        JPanel footer = new JPanel(new java.awt.BorderLayout(0, 12));
        footer.setOpaque(false);
        footer.add(status, java.awt.BorderLayout.NORTH);
        footer.add(startButton, java.awt.BorderLayout.SOUTH);

        root.add(heading, java.awt.BorderLayout.NORTH);
        root.add(racePanel, java.awt.BorderLayout.CENTER);
        root.add(footer, java.awt.BorderLayout.SOUTH);
        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private static void startRace(RacePanel racePanel, JLabel status, JButton startButton) {
        Thread raceCoordinator = new Thread(() -> {
            Thread[] dragons = new Thread[DRAGON_NAMES.length];
            for (int i = 0; i < dragons.length; i++) {
                dragons[i] = new DragonThread(i, racePanel);
                dragons[i].start();
            }

            try {
                for (Thread dragon : dragons) {
                    dragon.join();
                }
                System.out.println("A corrida terminou!");
                SwingUtilities.invokeLater(() -> {
                    status.setText("A corrida terminou! Todos cruzaram a linha de chegada.");
                    startButton.setText("Correr novamente");
                    startButton.setEnabled(true);
                });
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                SwingUtilities.invokeLater(() -> {
                    status.setText("A corrida foi interrompida.");
                    startButton.setText("Tentar novamente");
                    startButton.setEnabled(true);
                });
            }
        }, "Coordenador da corrida");
        raceCoordinator.start();
    }

    private static class DragonThread extends Thread {
        private final int dragonIndex;
        private final RacePanel racePanel;
        private final Random random = new Random();

        DragonThread(int dragonIndex, RacePanel racePanel) {
            super(DRAGON_NAMES[dragonIndex]);
            this.dragonIndex = dragonIndex;
            this.racePanel = racePanel;
        }

        @Override
        public void run() {
            int distance = 0;
            while (distance < 100) {
                try {
                    Thread.sleep(random.nextInt(401) + 100);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }

                distance += 10;
                int currentDistance = distance;
                SwingUtilities.invokeLater(() -> racePanel.setDistance(dragonIndex, currentDistance));
            }
            System.out.println(getName() + " cruzou a linha de chegada!");
        }
    }

    private static class RacePanel extends JPanel {
        private final int[] distances = new int[DRAGON_NAMES.length];

        RacePanel() {
            setBackground(PANEL);
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
            ));
        }

        void resetRace() {
            for (int i = 0; i < distances.length; i++) {
                distances[i] = 0;
            }
            repaint();
        }

        void setDistance(int index, int distance) {
            distances[index] = distance;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int left = 185;
            int right = getWidth() - 70;
            int trackWidth = right - left;
            int top = 60;
            int laneHeight = (getHeight() - 95) / DRAGON_NAMES.length;

            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            g.setColor(MUTED);
            for (int marker = 0; marker <= 100; marker += 20) {
                int x = left + trackWidth * marker / 100;
                g.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, new float[] {4, 5}, 0));
                g.drawLine(x, top - 8, x, top + laneHeight * DRAGON_NAMES.length - 12);
                String label = marker + " m";
                FontMetrics metrics = g.getFontMetrics();
                g.drawString(label, x - metrics.stringWidth(label) / 2, top - 18);
            }

            for (int i = 0; i < DRAGON_NAMES.length; i++) {
                int laneTop = top + i * laneHeight;
                int centerY = laneTop + laneHeight / 2;
                g.setColor(new Color(51, 65, 85));
                g.setStroke(new BasicStroke(1));
                g.drawLine(18, laneTop + laneHeight - 4, getWidth() - 18, laneTop + laneHeight - 4);

                g.setColor(DRAGON_COLORS[i]);
                g.fillOval(22, centerY - 7, 14, 14);
                g.setFont(new Font("SansSerif", Font.BOLD, 14));
                g.drawString(DRAGON_NAMES[i], 44, centerY + 5);

                int dragonX = left + (trackWidth - 25) * distances[i] / 100;
                drawDragon(g, dragonX, centerY, DRAGON_COLORS[i]);

                g.setColor(Color.WHITE);
                g.setFont(new Font("SansSerif", Font.BOLD, 13));
                String distanceLabel = distances[i] + " m";
                int labelX = Math.min(dragonX + 30, right - 35);
                g.drawString(distanceLabel, labelX, centerY + 5);
            }

            int finishX = right + 8;
            g.setColor(Color.WHITE);
            g.setStroke(new BasicStroke(3));
            g.drawLine(finishX, top - 8, finishX, top + laneHeight * DRAGON_NAMES.length - 12);
            drawCheckeredFlag(g, finishX - 10, top - 28);
            g.dispose();
        }

        private void drawDragon(Graphics2D g, int x, int centerY, Color color) {
            g.setColor(color.darker());
            Polygon tail = new Polygon(
                new int[] {x - 11, x - 24, x - 11},
                new int[] {centerY - 3, centerY - 10, centerY + 2},
                3
            );
            g.fillPolygon(tail);

            g.setColor(color);
            g.fillOval(x - 15, centerY - 9, 25, 18);
            g.fillOval(x + 5, centerY - 11, 16, 15);
            g.fillOval(x - 9, centerY + 5, 6, 8);
            g.fillOval(x + 3, centerY + 5, 6, 8);

            g.setColor(color.brighter());
            Polygon spikes = new Polygon(
                new int[] {x - 8, x - 3, x + 1, x + 5, x + 9},
                new int[] {centerY - 8, centerY - 16, centerY - 8, centerY - 15, centerY - 7},
                5
            );
            g.fillPolygon(spikes);

            g.setColor(Color.WHITE);
            g.fillOval(x + 15, centerY - 6, 3, 3);
            g.setColor(new Color(15, 23, 42));
            g.fillOval(x + 16, centerY - 6, 1, 2);
        }

        private void drawCheckeredFlag(Graphics2D g, int x, int y) {
            int size = 8;
            for (int row = 0; row < 2; row++) {
                for (int column = 0; column < 2; column++) {
                    g.setColor((row + column) % 2 == 0 ? Color.WHITE : new Color(15, 23, 42));
                    g.fillRect(x + column * size, y + row * size, size, size);
                }
            }
        }
    }
}
