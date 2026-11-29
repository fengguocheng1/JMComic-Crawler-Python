// 矩形类
class Rectangle {
    protected double width;   // 宽
    protected double height;  // 高

    public Rectangle() {
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // 返回面积
    public double getArea() {
        return width * height;
    }

    // 计算周长
    public double getPerimeter() {
        return 2 * (width + height);
    }

    public String toString() {
        return "矩形[宽=" + width + ", 高=" + height + "]";
    }
}

// 正方形类，派生自矩形类
class Square extends Rectangle {
    public Square(double side) {
        super(side, side);   // 边长同时作为宽和高传给父类
    }

    // 重写面积方法
    @Override
    public double getArea() {
        return width * width;   // 正方形：边长 × 边长
    }

    // 重写周长方法
    @Override
    public double getPerimeter() {
        return 4 * width;       // 正方形：4 × 边长
    }

    @Override
    public String toString() {
        return "正方形[边长=" + width + "]";
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        // 父类引用指向子类对象，数组中存放两种类型的对象
        Rectangle[] arr = new Rectangle[]{
                new Rectangle(3, 4),
                new Square(5),
                new Rectangle(2, 6),
                new Square(3)
        };

        double totalArea = 0;
        for (Rectangle r : arr) {
            // 多态：同样调用 getArea()，运行时按对象实际类型执行对应方法
            System.out.println(r + " 面积=" + r.getArea() + " 周长=" + r.getPerimeter());
            totalArea += r.getArea();
        }

        System.out.println("面积之和 = " + totalArea);
    }
}
