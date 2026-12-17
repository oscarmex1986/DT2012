//IMPORTANT! REQUIRES StdDraw.java to exist in the same folder

public class Circle {
    private double centerX;
    private double centerY;
    private double radius;
    private Color color;

    public Circle(double x, double y, double r, Color c) {
        centerX = x;
        centerY = y;
        radius = r;
        color = c;
    }

    // Your method here
    
    public void draw() {
        StdDraw.setPenColor(color);
        StdDraw.filledCircle(centerX, centerY, radius);
    }

    public static void main(String[] args) {
        Circle c = new Circle(2, 2, 1, Color.blue);
        StdDraw.setXscale(0, 5);
        StdDraw.setYscale(0, 5);
        c.draw();
        // Print what your method returns
    }
}
