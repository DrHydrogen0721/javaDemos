package javaDemos.Demo3;

import java.util.Scanner;

public class Demo3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入圆的半径");
        double radius = scanner.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.println("圆的面积为：\n" + area);
    }
}
