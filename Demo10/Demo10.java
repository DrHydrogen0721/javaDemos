package javaDemos.Demo10;

import java.lang.reflect.Method;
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

// 使用反射调用BankAccount类中的deposit方法
public class Demo10 {
    public static void main(String[] args) {
        try {
            // 获取BankAccount类的Class对象
            Class<?> bankAccountClass = BankAccount.class;

            // 创建BankAccount实例
            Object bankAccount = bankAccountClass.newInstance();

            // 获取deposit方法，参数类型为double
            Method depositMethod = bankAccountClass.getMethod("deposit", double.class);

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== 反射调用存款方法 ===");
                System.out.println("1. 使用反射调用deposit方法");
                System.out.println("2. 查看余额");
                System.out.println("3. 退出");
                System.out.print("请选择操作：");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("请输入存款金额：");
                        double amount = scanner.nextDouble();

                        // 使用反射调用deposit方法
                        depositMethod.invoke(bankAccount, amount);
                        break;
                    case 2:
                        // 使用反射调用checkBalance方法
                        Method checkBalanceMethod = bankAccountClass.getMethod("checkBalance");
                        checkBalanceMethod.invoke(bankAccount);
                        break;
                    case 3:
                        System.out.println("感谢使用！");
                        scanner.close();
                        return;
                    default:
                        System.out.println("无效选择，请重新输入！");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}