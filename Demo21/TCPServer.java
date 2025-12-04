package javaDemos.Demo21;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPServer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TCP服务器 (仅接收模式) ===");
        System.out.print("请输入服务器端口号 (默认 8888): ");
        String portInput = scanner.nextLine();
        int port = portInput.isEmpty() ? 8888 : Integer.parseInt(portInput);

        System.out.println("启动服务器...");
        startServer(port);
    }

    public static void startServer(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("服务器启动成功，监听端口: " + port);
            System.out.println("等待客户端连接...");
            System.out.println("服务器将只接收消息，不发送回复");

            while (true) {
                // 等待客户端连接
                Socket clientSocket = serverSocket.accept();
                System.out.println("\n=== 新客户端连接: " + clientSocket.getInetAddress() + " ===");

                // 为每个客户端创建新线程处理
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.out.println("服务器错误: " + e.getMessage());
        }
    }

    // 客户端处理线程
    static class ClientHandler implements Runnable {
        private Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))
            ) {
                String inputLine;
                int messageCount = 0;

                // 只接收客户端消息，不发送回复
                while ((inputLine = in.readLine()) != null) {
                    messageCount++;
                    System.out.println("收到消息 #" + messageCount + " 来自 " +
                            clientSocket.getInetAddress() + ": " + inputLine);

                    if ("bye".equalsIgnoreCase(inputLine)) {
                        System.out.println("客户端 " + clientSocket.getInetAddress() + " 请求断开连接");
                        break;
                    }
                }

                System.out.println("客户端 " + clientSocket.getInetAddress() + " 断开连接");
                System.out.println("总共接收消息: " + messageCount + " 条");
                clientSocket.close();
            } catch (IOException e) {
                System.out.println("客户端处理错误: " + e.getMessage());
            }
        }
    }
}