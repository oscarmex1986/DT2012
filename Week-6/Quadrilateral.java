//IMPORTANT! REQUIRES StdDraw.java to exist in the same folder
import java.awt.Color;

public class Quadrilateral {
    private double[] x = new double[4];
    private double[] y = new double[4];
    private Color color;

    public Quadrilateral(double[] xCoords, double[] yCoords, Color c) {
        for (int i = 0; i < 4; i++) {
            x[i] = xCoords[i];
            y[i] = yCoords[i];
        }
        color = c;
    }

    // Your method here

    public void draw() {
        StdDraw.setPenColor(color);
        StdDraw.filledPolygon(x, y);
    }

    public static void main(String[] args) {
        double[] x = {1, 3, 3, 1};
        double[] y = {1, 1, 3, 3};
        Quadrilateral q = new Quadrilateral(x, y, Color.green);
        StdDraw.setXscale(0, 6);
        StdDraw.setYscale(0, 6);
        q.draw();
        // Draw what your method does
    }
}
