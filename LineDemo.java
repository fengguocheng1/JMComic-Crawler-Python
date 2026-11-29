class Point {
    protected int x, y;

    Point() {
    }

    Point(int a, int b) {          // 空1：Point（构造方法名与类名相同）
        setPoint(a, b);
    }

    public void setPoint(int a, int b) {
        x = a;
        y = b;
    }
}

class Line extends Point {         // 空2：extends
    protected int x, y;

    Line(int a, int b) {
        super(a, b);               // 空3：super（调用父类构造方法）
        setLine(a, b);
    }

    public void setLine(int x, int y) {
        this.x = x + x;
        this.y = y + y;
    }

    public double length() {
        int x1 = super.x, y1 = super.y, x2 = this.x, y2 = this.y;  // 空4：super
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    public String toString() {
        return "直线端点：[" + super.x + "," + super.y + "][" + x + "," + y + "]直线长度：" + this.length();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;                // 空5：this
    }
}

public class LineDemo {
    public static void main(String args[]) {
        Line line = new Line(50, 50);   // 空6：new
        System.out.println("\n" + line.toString());
    }
}
