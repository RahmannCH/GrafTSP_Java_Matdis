package sistem_pakar_diabetes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class TSPLaptop extends JPanel implements ActionListener {

    // Koordinat titik lokasi
    private final int[][] points = {
        {400, 300}, // 0: KOS BENI
        {390, 310}, // 1: SHAP Computer
        {410, 400}, // 2: AGM Bjb
        {420, 200}, // 3: H2Oc-S Computer
        {250, 150}, // 4: IT Komp
        {100, 160}  // 5: Metrocomp
    };

    private final String[] pointLabels = {
        "0: KOS BENI",
        "1: SHAP Computer",
        "2: AGM Computer",
        "3: H2Oc-S Computer",
        "4: IT Komp",
        "5: Metrocomp"
    };

    private int[] path;

    // Variabel animasi
    private int currentSegment = 0;
    private double progress = 0.0;
    private final javax.swing.Timer timer;

    public TSPLaptop() {
        this.path = solveNearestNeighbor(0); // Titik awal

        System.out.println("Rute Terhitung (Nearest Neighbor): " + Arrays.toString(this.path));

        timer = new javax.swing.Timer(20, this); // 50 FPS
        timer.start();
    }

    private double calculateDistance(int p1, int p2) {
        int x1 = points[p1][0];
        int y1 = points[p1][1];
        int x2 = points[p2][0];
        int y2 = points[p2][1];
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    private int[] solveNearestNeighbor(int startNode) {
        List<Integer> route = new ArrayList<>();
        boolean[] visited = new boolean[points.length];

        int currentNode = startNode;
        route.add(currentNode);
        visited[currentNode] = true;

        for (int i = 1; i < points.length; i++) {
            int nearestNeighbor = -1;
            double minDistance = Double.MAX_VALUE;

            for (int neighbor = 0; neighbor < points.length; neighbor++) {
                if (!visited[neighbor]) {
                    double distance = calculateDistance(currentNode, neighbor);
                    if (distance < minDistance) {
                        minDistance = distance;
                        nearestNeighbor = neighbor;
                    }
                }
            }

            if (nearestNeighbor != -1) {
                currentNode = nearestNeighbor;
                route.add(currentNode);
                visited[currentNode] = true;
            }
        }

        route.add(startNode);

        int[] finalPath = new int[route.size()];
        for (int i = 0; i < route.size(); i++) {
            finalPath[i] = route.get(i);
        }
        return finalPath;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        progress += 0.01;
        if (progress >= 1.0) {
            progress = 0.0;
            currentSegment++;
            if (currentSegment >= path.length - 1) {
                currentSegment = 0;
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(3));

        // Gambar titik dan label
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        for (int i = 0; i < points.length; i++) {
            g2.fillOval(points[i][0] - 6, points[i][1] - 6, 12, 12);
            g2.drawString(pointLabels[i], points[i][0] + 10, points[i][1] + 10);
        }

        // Gambar rute utama
        g2.setColor(Color.GRAY);
        for (int i = 0; i < path.length - 1; i++) {
            int a = path[i];
            int b = path[i + 1];
            g2.drawLine(points[a][0], points[a][1], points[b][0], points[b][1]);
        }

        // Gambar animasi perjalanan
        int start = path[currentSegment];
        int end = path[currentSegment + 1];
        int x1 = points[start][0];
        int y1 = points[start][1];
        int x2 = points[end][0];
        int y2 = points[end][1];

        int animX = (int) (x1 + (x2 - x1) * progress);
        int animY = (int) (y1 + (y2 - y1) * progress);

        g2.setColor(Color.CYAN);
        g2.drawLine(x1, y1, animX, animY);

        g2.setColor(Color.RED);
        g2.fillOval(animX - 6, animY - 6, 12, 12);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("TSP Animation - Rute Banjarmasin (Nearest Neighbor)");
        TSPLaptop anim = new TSPLaptop();
        frame.add(anim);
        frame.setSize(550, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
