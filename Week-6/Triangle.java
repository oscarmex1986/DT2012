// IMPORTANT! REQUIRES StdDraw.java to exist in the same folder
import java.awt.Color;

public class Triangle {
    private double xA;
    private double yA;
    private double xB;
    private double yB;
    private double xC;
    private double yC;
    private Color color;

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3, Color c) {
        xA = x1; yA = y1;
        xB = x2; yB = y2;
        xC = x3; yC = y3;
        color = c;
    }

    // Your method here

    public void draw() {
        double[] x = {xA, xB, xC};
        double[] y = {yA, yB, yC};
        StdDraw.setPenColor(color);
        StdDraw.filledPolygon(x, y);
    }

    public static void main(String[] a) {
        Triangle t = new Triangle(0,0, 3,0, 3,4, Color.red);
        StdDraw.setXscale(-1,5);
        StdDraw.setYscale(-1,5);
        t.draw();
        // Print what your method returns
    }
}
