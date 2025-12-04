package javaDemos.Demo29;

import java.util.*;
import java.text.DecimalFormat;

// Shape 接口
interface Shape {
    double calculateArea(); // 计算面积
    double calculatePerimeter(); // 计算周长
    String getShapeName(); // 获取图形名称
    void displayInfo(); // 显示图形信息
}

// 圆形类
class Circle implements Shape {
    private double radius;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("半径必须大于0");
        }
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String getShapeName() {
        return "圆形";
    }

    @Override
    public void displayInfo() {
        System.out.println("图形名称: " + getShapeName());
        System.out.println("半径: " + radius);
        System.out.println("面积: " + df.format(calculateArea()));
        System.out.println("周长: " + df.format(calculatePerimeter()));
    }

    public double getRadius() {
        return radius;
    }
}

// 矩形类
class Rectangle implements Shape {
    private double length;
    private double width;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("长和宽必须大于0");
        }
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    @Override
    public String getShapeName() {
        return "矩形";
    }

    @Override
    public void displayInfo() {
        System.out.println("图形名称: " + getShapeName());
        System.out.println("长: " + length + ", 宽: " + width);
        System.out.println("面积: " + df.format(calculateArea()));
        System.out.println("周长: " + df.format(calculatePerimeter()));
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

// 三角形类
class Triangle implements Shape {
    private double sideA;
    private double sideB;
    private double sideC;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public Triangle(double sideA, double sideB, double sideC) {
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("三条边不能构成有效的三角形");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    private boolean isValidTriangle(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 &&
                a + b > c && a + c > b && b + c > a;
    }

    @Override
    public double calculateArea() {
        // 使用海伦公式计算三角形面积
        double s = calculatePerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public String getShapeName() {
        return "三角形";
    }

    @Override
    public void displayInfo() {
        System.out.println("图形名称: " + getShapeName());
        System.out.println("边长: " + sideA + ", " + sideB + ", " + sideC);
        System.out.println("面积: " + df.format(calculateArea()));
        System.out.println("周长: " + df.format(calculatePerimeter()));
    }

    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }
}

// 图形管理器类
public class Demo29 {
    private List<Shape> shapes;
    private Scanner scanner;

    public Demo29() {
        shapes = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Demo29 manager = new Demo29();
        manager.run();
    }

    public void run() {
        while (true) {
            System.out.println("\n=== 图形计算系统 ===");
            System.out.println("1. 添加圆形");
            System.out.println("2. 添加矩形");
            System.out.println("3. 添加三角形");
            System.out.println("4. 显示所有图形信息");
            System.out.println("5. 计算总面积");
            System.out.println("6. 计算总周长");
            System.out.println("7. 清空所有图形");
            System.out.println("8. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addCircle();
                    break;
                case 2:
                    addRectangle();
                    break;
                case 3:
                    addTriangle();
                    break;
                case 4:
                    displayAllShapes();
                    break;
                case 5:
                    calculateTotalArea();
                    break;
                case 6:
                    calculateTotalPerimeter();
                    break;
                case 7:
                    clearAllShapes();
                    break;
                case 8:
                    System.out.println("感谢使用图形计算系统！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private void addCircle() {
        try {
            System.out.print("请输入圆的半径: ");
            double radius = scanner.nextDouble();
            Circle circle = new Circle(radius);
            shapes.add(circle);
            System.out.println("圆形添加成功！");
            circle.displayInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    private void addRectangle() {
        try {
            System.out.print("请输入矩形的长: ");
            double length = scanner.nextDouble();
            System.out.print("请输入矩形的宽: ");
            double width = scanner.nextDouble();
            Rectangle rectangle = new Rectangle(length, width);
            shapes.add(rectangle);
            System.out.println("矩形添加成功！");
            rectangle.displayInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    private void addTriangle() {
        try {
            System.out.print("请输入三角形的第一条边: ");
            double sideA = scanner.nextDouble();
            System.out.print("请输入三角形的第二条边: ");
            double sideB = scanner.nextDouble();
            System.out.print("请输入三角形的第三条边: ");
            double sideC = scanner.nextDouble();
            Triangle triangle = new Triangle(sideA, sideB, sideC);
            shapes.add(triangle);
            System.out.println("三角形添加成功！");
            triangle.displayInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    private void displayAllShapes() {
        if (shapes.isEmpty()) {
            System.out.println("当前没有图形数据！");
            return;
        }

        System.out.println("\n=== 所有图形信息 ===");
        for (int i = 0; i < shapes.size(); i++) {
            System.out.println("图形 " + (i + 1) + ":");
            shapes.get(i).displayInfo();
            System.out.println("-------------------");
        }
    }

    private void calculateTotalArea() {
        if (shapes.isEmpty()) {
            System.out.println("当前没有图形数据！");
            return;
        }

        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }

        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("所有图形的总面积: " + df.format(totalArea));
    }

    private void calculateTotalPerimeter() {
        if (shapes.isEmpty()) {
            System.out.println("当前没有图形数据！");
            return;
        }

        double totalPerimeter = 0;
        for (Shape shape : shapes) {
            totalPerimeter += shape.calculatePerimeter();
        }

        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("所有图形的总周长: " + df.format(totalPerimeter));
    }

    private void clearAllShapes() {
        shapes.clear();
        System.out.println("所有图形数据已清空！");
    }

    // 演示接口的多态特性
    public void demonstratePolymorphism() {
        System.out.println("\n=== 接口多态特性演示 ===");

        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Circle(5));
        shapeList.add(new Rectangle(4, 6));
        shapeList.add(new Triangle(3, 4, 5));

        // 使用接口类型引用调用方法，展示多态
        for (Shape shape : shapeList) {
            System.out.println("图形类型: " + shape.getShapeName());
            System.out.println("面积: " + shape.calculateArea());
            System.out.println("周长: " + shape.calculatePerimeter());
            System.out.println("-------------------");
        }
    }
}