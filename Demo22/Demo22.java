package javaDemos.Demo22;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Demo22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 字符出现次数统计器 ===");
            System.out.println("1. 统计字符串中的字符出现次数");
            System.out.println("2. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    countCharacters(scanner);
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

    public static void countCharacters(Scanner scanner) {
        System.out.print("请输入要统计的字符串: ");
        String input = scanner.nextLine();

        if (input == null || input.trim().isEmpty()) {
            System.out.println("输入字符串不能为空！");
            return;
        }

        // 使用HashMap统计字符出现次数
        Map<Character, Integer> charCountMap = new HashMap<>();

        // 遍历字符串中的每个字符
        for (char c : input.toCharArray()) {
            // 如果字符已经在Map中，增加计数
            if (charCountMap.containsKey(c)) {
                charCountMap.put(c, charCountMap.get(c) + 1);
            } else {
                // 如果字符不在Map中，添加并设置计数为1
                charCountMap.put(c, 1);
            }
        }

        // 显示统计结果
        System.out.println("\n字符出现次数统计结果:");
        System.out.println("输入字符串: \"" + input + "\"");
        System.out.println("字符串长度: " + input.length());
        System.out.println("不同字符数量: " + charCountMap.size());
        System.out.println("\n详细统计:");

        // 按字符顺序显示统计结果
        for (char c : charCountMap.keySet()) {
            int count = charCountMap.get(c);
            // 处理特殊字符的显示
            String charDisplay;
            if (c == ' ') {
                charDisplay = "[空格]";
            } else if (c == '\t') {
                charDisplay = "[制表符]";
            } else if (c == '\n') {
                charDisplay = "[换行符]";
            } else {
                charDisplay = String.valueOf(c);
            }

            System.out.printf("字符 '%s': 出现 %d 次 (%.2f%%)%n",
                    charDisplay, count, (count * 100.0 / input.length()));
        }

        // 找出出现次数最多的字符
        if (!charCountMap.isEmpty()) {
            char mostFrequentChar = ' ';
            int maxCount = 0;

            for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    mostFrequentChar = entry.getKey();
                }
            }

            String mostFrequentDisplay;
            if (mostFrequentChar == ' ') {
                mostFrequentDisplay = "[空格]";
            } else if (mostFrequentChar == '\t') {
                mostFrequentDisplay = "[制表符]";
            } else if (mostFrequentChar == '\n') {
                mostFrequentDisplay = "[换行符]";
            } else {
                mostFrequentDisplay = String.valueOf(mostFrequentChar);
            }

            System.out.println("\n出现最频繁的字符: '" + mostFrequentDisplay +
                    "'，出现了 " + maxCount + " 次");
        }
    }
}