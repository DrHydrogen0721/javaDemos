package javaDemos.Demo14;

import java.util.Scanner;

// 水果类，实现Comparable接口以便比较
class Fruit implements Comparable<Fruit> {
    private String name;
    private double price;

    public Fruit(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // 实现Comparable接口的compareTo方法，按价格比较
    @Override
    public int compareTo(Fruit other) {
        return Double.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return name + " (价格: " + price + ")";
    }
}

public class Demo14 {

    // 泛型方法，接受任意实现了Comparable接口的类型数组
    public static <T extends Comparable<T>> T findMax(T[] array) {
        if (array == null || array.length == 0) {
            return null;
        }

        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 泛型最大值查找器 ===");
            System.out.println("1. 查找整型数组最大值");
            System.out.println("2. 查找双精度数组最大值");
            System.out.println("3. 查找字符串数组最大值");
            System.out.println("4. 查找字符数组最大值");
            System.out.println("5. 查找水果数组最大值(按价格)");
            System.out.println("6. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    handleIntegerArray(scanner);
                    break;
                case 2:
                    handleDoubleArray(scanner);
                    break;
                case 3:
                    handleStringArray(scanner);
                    break;
                case 4:
                    handleCharArray(scanner);
                    break;
                case 5:
                    handleFruitArray(scanner);
                    break;
                case 6:
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    // 处理整型数组
    public static void handleIntegerArray(Scanner scanner) {
        System.out.print("请输入整型数组的大小：");
        int size = scanner.nextInt();

        Integer[] array = new Integer[size];
        System.out.println("请输入" + size + "个整数：");
        for (int i = 0; i < size; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        Integer max = findMax(array);
        System.out.println("整型数组最大值: " + max);
    }

    // 处理双精度数组
    public static void handleDoubleArray(Scanner scanner) {
        System.out.print("请输入双精度数组的大小：");
        int size = scanner.nextInt();

        Double[] array = new Double[size];
        System.out.println("请输入" + size + "个双精度数：");
        for (int i = 0; i < size; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            array[i] = scanner.nextDouble();
        }

        Double max = findMax(array);
        System.out.println("双精度数组最大值: " + max);
    }

    // 处理字符串数组
    public static void handleStringArray(Scanner scanner) {
        System.out.print("请输入字符串数组的大小：");
        int size = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        String[] array = new String[size];
        System.out.println("请输入" + size + "个字符串：");
        for (int i = 0; i < size; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            array[i] = scanner.nextLine();
        }

        String max = findMax(array);
        System.out.println("字符串数组最大值: " + max);
    }

    // 处理字符数组
    public static void handleCharArray(Scanner scanner) {
        System.out.print("请输入字符数组的大小：");
        int size = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        Character[] array = new Character[size];
        System.out.println("请输入" + size + "个字符：");
        for (int i = 0; i < size; i++) {
            System.out.print("元素 " + (i + 1) + ": ");
            String input = scanner.nextLine();
            if (input.length() > 0) {
                array[i] = input.charAt(0);
            }
        }

        Character max = findMax(array);
        System.out.println("字符数组最大值: " + max);
    }

    // 处理水果数组
    public static void handleFruitArray(Scanner scanner) {
        System.out.print("请输入水果数组的大小：");
        int size = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        Fruit[] array = new Fruit[size];
        System.out.println("请输入" + size + "种水果的信息：");
        for (int i = 0; i < size; i++) {
            System.out.print("水果 " + (i + 1) + " 名称: ");
            String name = scanner.nextLine();
            System.out.print("水果 " + (i + 1) + " 价格: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // 消耗换行符

            array[i] = new Fruit(name, price);
        }

        Fruit max = findMax(array);
        System.out.println("水果数组最大值(按价格): " + max);

        // 显示所有水果信息
        System.out.println("\n所有水果信息:");
        for (Fruit fruit : array) {
            System.out.println(fruit);
        }
    }
}