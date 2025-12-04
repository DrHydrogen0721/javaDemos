package javaDemos.Demo13;

import java.util.Scanner;

public class Demo13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 获取数组大小
        System.out.print("请输入数组的大小：");
        int size = scanner.nextInt();

        // 创建数组
        int[] array = new int[size];

        // 输入数组元素
        System.out.println("请输入" + size + "个整数：");
        for (int i = 0; i < size; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        // 输出原始数组
        System.out.print("原始数组：");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // 逆序输出数组
        System.out.print("逆序输出：");
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}