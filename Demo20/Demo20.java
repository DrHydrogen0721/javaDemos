package javaDemos.Demo20;

import java.io.*;
import java.util.Scanner;

public class Demo20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 文件单词统计器 ===");
            System.out.println("1. 统计文件单词数量");
            System.out.println("2. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    countWordsInFile(scanner);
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

    public static void countWordsInFile(Scanner scanner) {
        System.out.print("请输入文件路径（例如：test.txt）：");
        String filePath = scanner.nextLine();

        try {
            int wordCount = countWords(filePath);
            System.out.println("文件 '" + filePath + "' 中的单词数量: " + wordCount);
        } catch (FileNotFoundException e) {
            System.out.println("错误：文件未找到 - " + filePath);
        } catch (IOException e) {
            System.out.println("错误：读取文件时发生错误 - " + e.getMessage());
        }
    }

    public static int countWords(String filePath) throws IOException {
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                // 使用正则表达式分割单词：一个或多个非单词字符作为分隔符
                String[] words = line.split("\\W+");

                for (String word : words) {
                    // 只计算非空字符串
                    if (!word.trim().isEmpty()) {
                        wordCount++;
                    }
                }
            }
        }

        return wordCount;
    }
}