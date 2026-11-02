package J04001;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            double x1 = sc.nextDouble();
            double y2 = sc.nextDouble();
            double x2 = sc.nextDouble();
            double y1 = sc.nextDouble();
            Point p1 = new Point(x1,y1);
            Point p2 = new Point(x2, y2);
            System.out.println(String.format("%.4f", p1.distance(p2)));
        }
    }
}

class Point {
    private double x;
    private double y;
    
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point that){
        return Math.sqrt((this.x -that.x)*(this.x - that.x) + (this.y - that.y)*(this.y - that.y));
    }
}
