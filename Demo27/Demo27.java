package javaDemos.Demo27;

import java.util.*;

public class Demo27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== TreeSet 自动排序演示 ===");
            System.out.println("1. 输入整数并自动排序");
            System.out.println("2. 输入字符串并自动排序");
            System.out.println("3. 水果排序");
            System.out.println("4. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    sortIntegers(scanner);
                    break;
                case 2:
                    sortStrings(scanner);
                    break;
                case 3:
                    sortFruits(scanner);
                    break;
                case 4:
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    public static void sortIntegers(Scanner scanner) {
        TreeSet<Integer> numberSet = new TreeSet<>();

        System.out.print("请输入要输入的整数个数：");
        int count = scanner.nextInt();

        System.out.println("请输入" + count + "个整数：");
        for (int i = 0; i < count; i++) {
            System.out.print("整数 " + (i + 1) + ": ");
            numberSet.add(scanner.nextInt());
        }

        // 显示排序结果
        System.out.println("\n=== 自动排序结果 ===");
        System.out.println("输入的数字: " + numberSet);
        System.out.println("元素数量: " + numberSet.size());

        // 显示一些TreeSet的特性
        if (!numberSet.isEmpty()) {
            System.out.println("第一个元素(最小值): " + numberSet.first());
            System.out.println("最后一个元素(最大值): " + numberSet.last());

            // 显示大于某个值的元素
            System.out.print("请输入一个数字，查看大于该数字的元素: ");
            int threshold = scanner.nextInt();
            SortedSet<Integer> greaterSet = numberSet.tailSet(threshold + 1);
            System.out.println("大于 " + threshold + " 的元素: " + greaterSet);

            // 显示小于某个值的元素
            SortedSet<Integer> lessSet = numberSet.headSet(threshold);
            System.out.println("小于 " + threshold + " 的元素: " + lessSet);
        }
    }

    public static void sortStrings(Scanner scanner) {
        TreeSet<String> stringSet = new TreeSet<>();

        System.out.print("请输入要输入的字符串个数：");
        int count = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        System.out.println("请输入" + count + "个字符串：");
        for (int i = 0; i < count; i++) {
            System.out.print("字符串 " + (i + 1) + ": ");
            stringSet.add(scanner.nextLine());
        }

        // 显示排序结果
        System.out.println("\n=== 自动排序结果 ===");
        System.out.println("输入的字符串: " + stringSet);
        System.out.println("元素数量: " + stringSet.size());

        if (!stringSet.isEmpty()) {
            System.out.println("第一个元素: " + stringSet.first());
            System.out.println("最后一个元素: " + stringSet.last());

            // 显示指定范围内的元素
            System.out.print("请输入起始字符串: ");
            String from = scanner.nextLine();
            System.out.print("请输入结束字符串: ");
            String to = scanner.nextLine();

            SortedSet<String> subSet = stringSet.subSet(from, to);
            System.out.println("从 '" + from + "' 到 '" + to + "' 的元素: " + subSet);
        }
    }

    public static void sortFruits(Scanner scanner) {
        // 使用TreeSet存储水果对象
        TreeSet<Fruit> fruitSet = new TreeSet<>();

        System.out.print("请输入要输入的水果个数：");
        int count = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        System.out.println("请输入" + count + "种水果的信息：");
        for (int i = 0; i < count; i++) {
            System.out.println("水果 " + (i + 1) + ":");
            System.out.print("  名称: ");
            String name = scanner.nextLine();
            System.out.print("  价格: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // 消耗换行符

            fruitSet.add(new Fruit(name, price));
        }

        // 显示排序结果
        System.out.println("\n=== 水果信息自动排序结果 ===");
        System.out.println("按价格升序排列:");
        for (Fruit fruit : fruitSet) {
            System.out.println(fruit);
        }

        // 显示最便宜和最贵的水果
        if (!fruitSet.isEmpty()) {
            System.out.println("\n最便宜的水果: " + fruitSet.first());
            System.out.println("最贵的水果: " + fruitSet.last());
        }
    }

    // 水果类，实现Comparable接口
    static class Fruit implements Comparable<Fruit> {
        private String name;
        private double price;

        public Fruit(String name, double price) {
            this.name = name;
            this.price = price;
        }

        // 实现Comparable接口，按价格升序排列
        @Override
        public int compareTo(Fruit other) {
            // 按价格升序排列，如果价格相同则按名称升序排列
            if (this.price != other.price) {
                return Double.compare(this.price, other.price); // 升序
            } else {
                return this.name.compareTo(other.name); // 升序
            }
        }

        @Override
        public String toString() {
            return String.format("名称: %-8s 价格: ¥%.2f", name, price);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Fruit fruit = (Fruit) obj;
            return Double.compare(fruit.price, price) == 0 &&
                    Objects.equals(name, fruit.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, price);
        }
    }
}