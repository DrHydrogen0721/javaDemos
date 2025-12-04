package javaDemos.Demo9;

import java.util.Scanner;

// 自定义异常类
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class Demo9 {

    // 检查数字是否为正数的方法
    public static void checkPositiveNumber(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("输入的数字不能为负数！输入值：" + number);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 数字检查系统 ===");
            System.out.println("1. 检查数字");
            System.out.println("2. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("请输入一个数字：");
                        int number = scanner.nextInt();
                        checkPositiveNumber(number);
                        System.out.println("输入正确！数字 " + number + " 是正数或零。");
                    } catch (NegativeNumberException e) {
                        System.out.println("错误：" + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("输入格式错误！");
                    }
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
}