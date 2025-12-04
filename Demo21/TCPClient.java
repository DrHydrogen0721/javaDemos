package javaDemos.Demo21;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPClient {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TCP客户端 (仅发送模式) ===");
        System.out.print("请输入服务器地址 (默认 localhost): ");
        String host = scanner.nextLine();
        if (host.isEmpty()) host = "localhost";

        System.out.print("请输入服务器端口号 (默认 8888): ");
        String portInput = scanner.nextLine();
        int port = portInput.isEmpty() ? 8888 : Integer.parseInt(portInput);

        System.out.println("启动客户端...");
        startClient(host, port);
    }

    public static void startClient(String host, int port) {
        try (
                Socket socket = new Socket(host, port);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("已连接到服务器: " + host + ":" + port);
            System.out.println("注意：此客户端只发送消息，不接收服务器回复");
            System.out.println("输入消息发送给服务器，输入 'bye' 退出并断开连接");

            String userInput;
            int messageCount = 0;

            while (true) {
                System.out.print("输入消息 #" + (++messageCount) + ": ");
                userInput = scanner.nextLine();

                // 发送消息到服务器
                out.println(userInput);
                System.out.println("消息已发送");

                // 如果用户输入bye，退出循环
                if ("bye".equalsIgnoreCase(userInput)) {
                    System.out.println("发送断开连接请求");
                    break;
                }
            }

            System.out.println("连接关闭，总共发送消息: " + messageCount + " 条");
        } catch (UnknownHostException e) {
            System.out.println("无法找到服务器: " + host);
        } catch (IOException e) {
            System.out.println("客户端错误: " + e.getMessage());
        }
    }
}