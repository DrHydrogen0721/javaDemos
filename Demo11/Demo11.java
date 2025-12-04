package javaDemos.Demo11;

import java.io.*;
import java.util.Scanner;

public class Demo11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 文件读写操作 ===");
            System.out.println("1. 写入文件");
            System.out.println("2. 读取文件");
            System.out.println("3. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    writeToFile(scanner);
                    break;
                case 2:
                    readFromFile();
                    break;
                case 3:
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    // 写入文件方法
    public static void writeToFile(Scanner scanner) {
        try {
            System.out.print("请输入要写入文件的内容：");
            String content = scanner.nextLine();

            FileWriter writer = new FileWriter("output.txt");
            writer.write(content);
            writer.close();

            System.out.println("内容已成功写入文件！");
        } catch (IOException e) {
            System.out.println("写入文件时发生错误：" + e.getMessage());
        }
    }

    // 读取文件方法
    public static void readFromFile() {
        try {
            File file = new File("output.txt");

            if (!file.exists()) {
                System.out.println("文件不存在，请先写入内容！");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("文件内容：");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("读取文件时发生错误：" + e.getMessage());
        }
    }
}