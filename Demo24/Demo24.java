package javaDemos.Demo24;

import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Demo24 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 配置文件读取器 ===");
            System.out.println("1. 读取配置文件");
            System.out.println("2. 创建示例配置文件");
            System.out.println("3. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    readConfigFile(scanner);
                    break;
                case 2:
                    createSampleConfigFile();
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

    public static void readConfigFile(Scanner scanner) {
        System.out.print("请输入配置文件路径（例如：config.properties）：");
        String filePath = scanner.nextLine();

        Properties properties = new Properties();

        try (FileInputStream input = new FileInputStream(filePath)) {
            // 加载配置文件
            properties.load(input);

            // 显示配置文件内容
            System.out.println("\n=== 配置文件内容 ===");
            System.out.println("文件: " + filePath);
            System.out.println("配置项数量: " + properties.size());
            System.out.println("\n所有配置项:");

            // 获取所有键并排序，以便按顺序显示
            List<String> keys = new ArrayList<>();
            for (String key : properties.stringPropertyNames()) {
                keys.add(key);
            }
            Collections.sort(keys);

            // 显示每个配置项
            for (String key : keys) {
                String value = properties.getProperty(key);
                System.out.printf("%-25s = %s%n", key, value);
            }

            // 提供查询功能
            queryConfigProperties(scanner, properties);

        } catch (FileNotFoundException e) {
            System.out.println("错误：配置文件未找到 - " + filePath);
            System.out.println("请使用选项2创建示例配置文件");
        } catch (IOException e) {
            System.out.println("错误：读取配置文件时发生错误 - " + e.getMessage());
        }
    }

    public static void queryConfigProperties(Scanner scanner, Properties properties) {
        System.out.println("\n=== 配置项查询 ===");
        System.out.println("输入配置项名称进行查询，输入 'exit' 退出查询");

        while (true) {
            System.out.print("请输入配置项名称: ");
            String key = scanner.nextLine();

            if ("exit".equalsIgnoreCase(key)) {
                break;
            }

            String value = properties.getProperty(key);
            if (value != null) {
                System.out.println("配置项 '" + key + "' 的值: " + value);
            } else {
                System.out.println("配置项 '" + key + "' 不存在");
                System.out.println("可用的配置项: " + String.join(", ", properties.stringPropertyNames()));
            }
        }
    }

    public static void createSampleConfigFile() {
        String filePath = "config.properties";

        try (FileOutputStream output = new FileOutputStream(filePath)) {
            Properties properties = new Properties();

            // 添加示例配置项
            properties.setProperty("database.url", "jdbc:mysql://localhost:3306/mydb");
            properties.setProperty("database.username", "admin");
            properties.setProperty("database.password", "secret123");
            properties.setProperty("server.port", "8080");
            properties.setProperty("server.host", "localhost");
            properties.setProperty("logging.level", "INFO");
            properties.setProperty("cache.enabled", "true");
            properties.setProperty("cache.size", "1000");
            properties.setProperty("app.name", "MyApplication");
            properties.setProperty("app.version", "1.0.0");

            // 添加注释
            properties.store(output, "应用程序配置文件\n# 数据库配置");

            System.out.println("示例配置文件已创建: " + filePath);
            System.out.println("文件内容:");

            // 显示创建的文件内容
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.out.println("错误：创建示例配置文件时发生错误 - " + e.getMessage());
        }
    }

    // 额外功能：写入配置文件
    public static void writeConfigProperty(Scanner scanner) {
        System.out.print("请输入配置文件路径: ");
        String filePath = scanner.nextLine();

        Properties properties = new Properties();

        // 先读取现有配置
        try (FileInputStream input = new FileInputStream(filePath)) {
            properties.load(input);
        } catch (FileNotFoundException e) {
            System.out.println("配置文件不存在，将创建新文件");
        } catch (IOException e) {
            System.out.println("读取配置文件时发生错误: " + e.getMessage());
        }

        // 获取新的配置项
        System.out.print("请输入配置项名称: ");
        String key = scanner.nextLine();
        System.out.print("请输入配置项值: ");
        String value = scanner.nextLine();

        // 设置配置项
        properties.setProperty(key, value);

        // 保存到文件
        try (FileOutputStream output = new FileOutputStream(filePath)) {
            properties.store(output, "Updated configuration");
            System.out.println("配置项已成功写入文件");
        } catch (IOException e) {
            System.out.println("错误：写入配置文件时发生错误 - " + e.getMessage());
        }
    }
}