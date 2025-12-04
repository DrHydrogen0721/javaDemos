package javaDemos.Demo2;

import java.util.Scanner;

public class Demo2 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入第一个数");
        int a = scanner.nextInt();
        System.out.println("请输入第二个数");
        int b = scanner.nextInt();
        System.out.println("结果为：\n" + (a + b));
    }
}
