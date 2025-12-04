package javaDemos.Demo7;

import java.util.Scanner;

// 严格按照题目要求定义的BankAccount类
class BankAccount {
    private double balance;

    // 存款方法
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("成功存款：" + amount);
        } else {
            System.out.println("存款金额必须大于0");
        }
    }

    // 取款方法
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("成功取款：" + amount);
            } else {
                System.out.println("取款失败：余额不足");
            }
        } else {
            System.out.println("取款金额必须大于0");
        }
    }

    // 查看余额方法
    public void checkBalance() {
        System.out.println("当前余额：" + balance);
    }
}

// 主程序类，添加用户交互功能
public class Demo7 {
    public static void main(String[] args) {
        // 创建银行账户对象
        BankAccount account = new BankAccount();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 银行账户管理系统 ===");
            System.out.println("1. 存款");
            System.out.println("2. 取款");
            System.out.println("3. 查询余额");
            System.out.println("4. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入存款金额：");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("请输入取款金额：");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.checkBalance();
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
}