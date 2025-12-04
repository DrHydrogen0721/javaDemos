package javaDemos.Demo15;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Demo15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 集合去重系统 ===");
            System.out.println("1. 输入数字并去重");
            System.out.println("2. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    removeDuplicatesFromList(scanner);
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

    public static void removeDuplicatesFromList(Scanner scanner) {
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("请输入要输入的数字个数：");
        int count = scanner.nextInt();

        System.out.println("请输入" + count + "个数字：");
        for (int i = 0; i < count; i++) {
            System.out.print("数字 " + (i + 1) + ": ");
            numbers.add(scanner.nextInt());
        }

        // 显示原始列表
        System.out.println("原始列表: " + numbers);

        // 方法1: 使用HashSet去重（保持顺序）
        ArrayList<Integer> uniqueNumbers = removeDuplicatesWithOrder(numbers);
        System.out.println("去重后的列表(保持顺序): " + uniqueNumbers);

        // 方法2: 使用HashSet去重（不保持顺序）
        ArrayList<Integer> uniqueNumbers2 = removeDuplicates(numbers);
        System.out.println("去重后的列表(不保持顺序): " + uniqueNumbers2);
    }

    // 方法1: 使用HashSet去重，不保持原始顺序
    public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {
        Set<Integer> set = new HashSet<>(list);
        return new ArrayList<>(set);
    }

    // 方法2: 使用HashSet去重，保持原始顺序
    public static ArrayList<Integer> removeDuplicatesWithOrder(ArrayList<Integer> list) {
        Set<Integer> set = new HashSet<>();
        ArrayList<Integer> result = new ArrayList<>();

        for (Integer num : list) {
            if (set.add(num)) { // 如果元素成功添加到set中（即不重复）
                result.add(num);
            }
        }

        return result;
    }
}