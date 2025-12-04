package javaDemos.Demo16;

import java.util.Scanner;

public class Demo16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 合并两个有序数组 ===");
            System.out.println("1. 合并两个有序数组");
            System.out.println("2. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    mergeArrays(scanner);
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

    public static void mergeArrays(Scanner scanner) {
        // 输入第一个数组
        System.out.print("请输入第一个有序数组的大小：");
        int size1 = scanner.nextInt();
        int[] array1 = new int[size1];
        System.out.println("请输入第一个有序数组的元素（升序）：");
        for (int i = 0; i < size1; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            array1[i] = scanner.nextInt();
        }

        // 输入第二个数组
        System.out.print("请输入第二个有序数组的大小：");
        int size2 = scanner.nextInt();
        int[] array2 = new int[size2];
        System.out.println("请输入第二个有序数组的元素（升序）：");
        for (int i = 0; i < size2; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            array2[i] = scanner.nextInt();
        }

        // 显示输入的两个数组
        System.out.print("第一个数组: ");
        printArray(array1);
        System.out.print("第二个数组: ");
        printArray(array2);

        // 合并两个有序数组
        int[] mergedArray = mergeSortedArrays(array1, array2);

        // 显示合并后的数组
        System.out.print("合并后的有序数组: ");
        printArray(mergedArray);
    }

    // 合并两个有序数组的方法
    public static int[] mergeSortedArrays(int[] array1, int[] array2) {
        int[] result = new int[array1.length + array2.length];
        int i = 0, j = 0, k = 0;

        // 比较两个数组的元素，将较小的元素放入结果数组
        while (i < array1.length && j < array2.length) {
            if (array1[i] <= array2[j]) {
                result[k++] = array1[i++];
            } else {
                result[k++] = array2[j++];
            }
        }

        // 将剩余的元素复制到结果数组
        while (i < array1.length) {
            result[k++] = array1[i++];
        }

        while (j < array2.length) {
            result[k++] = array2[j++];
        }

        return result;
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