package javaDemos.Demo23;

import java.util.Scanner;

public class Demo23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 冒泡排序程序 ===");
            System.out.println("1. 输入数组并排序");
            System.out.println("2. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    sortArray(scanner);
                    break;
                case 2:
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    public static void sortArray(Scanner scanner) {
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

        // 显示原始数组
        System.out.print("原始数组：");
        printArray(array);

        // 执行冒泡排序
        bubbleSort(array);

        // 显示排序后的数组
        System.out.print("排序后的数组：");
        printArray(array);
    }

    // 冒泡排序算法实现
    public static void bubbleSort(int[] array) {
        int n = array.length;
        boolean swapped;

        System.out.println("\n开始冒泡排序过程：");

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            System.out.println("第 " + (i + 1) + " 轮排序:");

            for (int j = 0; j < n - i - 1; j++) {
                // 显示当前比较的两个元素
                System.out.print("  比较 " + array[j] + " 和 " + array[j + 1]);

                if (array[j] > array[j + 1]) {
                    // 交换元素
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                    System.out.println(" -> 交换");
                } else {
                    System.out.println(" -> 不交换");
                }

                // 显示当前数组状态
                System.out.print("  当前数组: ");
                printArray(array);
            }

            // 如果这一轮没有发生交换，说明数组已经有序
            if (!swapped) {
                System.out.println("本轮没有发生交换，数组已经有序，提前结束排序");
                break;
            }

            System.out.println("第 " + (i + 1) + " 轮结束后的数组: ");
            printArray(array);
            System.out.println();
        }

        System.out.println("排序完成！");
    }

    // 打印数组的方法
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}