package javaDemos.Demo26;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class Demo26 {
    private static final int DEFAULT_PORT = 8080;
    private static final int THREAD_POOL_SIZE = 10;
    private static ExecutorService threadPool;
    private static ServerSocket serverSocket;
    private static boolean isRunning = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 简单HTTP服务器 ===");
            System.out.println("1. 启动HTTP服务器");
            System.out.println("2. 停止HTTP服务器");
            System.out.println("3. 查看服务器状态");
            System.out.println("4. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    startHttpServer(scanner);
                    break;
                case 2:
                    stopHttpServer();
                    break;
                case 3:
                    showServerStatus();
                    break;
                case 4:
                    stopHttpServer(); // 确保服务器关闭
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    public static void startHttpServer(Scanner scanner) {
        if (isRunning) {
            System.out.println("HTTP服务器已经在运行中！");
            return;
        }

        System.out.print("请输入服务器端口号（默认 " + DEFAULT_PORT + "）: ");
        String portInput = scanner.nextLine();
        int port = portInput.isEmpty() ? DEFAULT_PORT : Integer.parseInt(portInput);

        try {
            serverSocket = new ServerSocket(port);
            threadPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
            isRunning = true;

            System.out.println("HTTP服务器已启动，监听端口: " + port);
            System.out.println("访问地址: http://localhost:" + port);
            System.out.println("支持路径:");
            System.out.println("  GET /          - 欢迎页面");
            System.out.println("  GET /time      - 当前时间");
            System.out.println("  GET /info      - 服务器信息");
            System.out.println("  GET /echo?msg= - 回显消息");

            // 启动服务器线程
            Thread serverThread = new Thread(() -> {
                while (isRunning) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        threadPool.execute(new HttpRequestHandler(clientSocket));
                    } catch (IOException e) {
                        if (isRunning) {
                            System.out.println("接受客户端连接时发生错误: " + e.getMessage());
                        }
                    }
                }
            });

            serverThread.start();

        } catch (IOException e) {
            System.out.println("启动HTTP服务器失败: " + e.getMessage());
            isRunning = false;
        }
    }

    public static void stopHttpServer() {
        if (!isRunning) {
            System.out.println("HTTP服务器未运行！");
            return;
        }

        System.out.println("正在停止HTTP服务器...");
        isRunning = false;

        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.out.println("关闭服务器套接字时发生错误: " + e.getMessage());
        }

        if (threadPool != null) {
            threadPool.shutdown();
            try {
                if (!threadPool.awaitTermination(5, TimeUnit.SECONDS)) {
                    threadPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                threadPool.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("HTTP服务器已停止");
    }

    public static void showServerStatus() {
        if (isRunning) {
            System.out.println("HTTP服务器状态: 运行中");
            if (serverSocket != null) {
                System.out.println("监听端口: " + serverSocket.getLocalPort());
            }
        } else {
            System.out.println("HTTP服务器状态: 已停止");
        }
    }

    // HTTP请求处理类
    static class HttpRequestHandler implements Runnable {
        private Socket clientSocket;

        public HttpRequestHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
            ) {
                // 读取HTTP请求
                String requestLine = in.readLine();
                if (requestLine == null) {
                    return;
                }

                System.out.println("收到请求: " + requestLine + " 来自 " +
                        clientSocket.getInetAddress().getHostAddress());

                // 解析请求
                String[] requestParts = requestLine.split(" ");
                if (requestParts.length < 2) {
                    sendErrorResponse(out, 400, "Bad Request");
                    return;
                }

                String method = requestParts[0];
                String path = requestParts[1];

                // 只处理GET请求
                if (!"GET".equals(method)) {
                    sendErrorResponse(out, 405, "Method Not Allowed");
                    return;
                }

                // 处理不同的路径
                handleGetRequest(out, path);

            } catch (IOException e) {
                System.out.println("处理HTTP请求时发生错误: " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    System.out.println("关闭客户端套接字时发生错误: " + e.getMessage());
                }
            }
        }

        private void handleGetRequest(PrintWriter out, String path) {
            // 解析路径和查询参数
            String[] pathParts = path.split("\\?");
            String requestPath = pathParts[0];
            Map<String, String> queryParams = new HashMap<>();

            if (pathParts.length > 1) {
                String queryString = pathParts[1];
                String[] params = queryString.split("&");
                for (String param : params) {
                    String[] keyValue = param.split("=");
                    if (keyValue.length == 2) {
                        queryParams.put(keyValue[0], keyValue[1]);
                    }
                }
            }

            // 根据路径返回不同的内容
            switch (requestPath) {
                case "/":
                    sendHtmlResponse(out, 200, "OK", generateWelcomePage());
                    break;
                case "/time":
                    sendHtmlResponse(out, 200, "OK", generateTimePage());
                    break;
                case "/info":
                    sendHtmlResponse(out, 200, "OK", generateInfoPage());
                    break;
                case "/echo":
                    String message = queryParams.getOrDefault("msg", "No message provided");
                    sendHtmlResponse(out, 200, "OK", generateEchoPage(message));
                    break;
                default:
                    sendErrorResponse(out, 404, "Not Found");
                    break;
            }
        }

        private void sendHtmlResponse(PrintWriter out, int statusCode, String statusText, String content) {
            out.println("HTTP/1.1 " + statusCode + " " + statusText);
            out.println("Content-Type: text/html; charset=UTF-8");
            out.println("Content-Length: " + content.getBytes().length);
            out.println("Connection: close");
            out.println(); // 空行分隔头部和主体
            out.println(content);
        }

        private void sendErrorResponse(PrintWriter out, int statusCode, String statusText) {
            String errorPage = "<html><head><title>Error " + statusCode + "</title></head>" +
                    "<body><h1>Error " + statusCode + ": " + statusText + "</h1>" +
                    "<p>The requested resource could not be processed.</p>" +
                    "</body></html>";
            sendHtmlResponse(out, statusCode, statusText, errorPage);
        }

        private String generateWelcomePage() {
            return "<html>" +
                    "<head><title>Simple HTTP Server</title></head>" +
                    "<body>" +
                    "<h1>欢迎使用简单HTTP服务器</h1>" +
                    "<p>这是一个使用Java实现的简单HTTP服务器</p>" +
                    "<ul>" +
                    "<li><a href='/time'>查看当前时间</a></li>" +
                    "<li><a href='/info'>查看服务器信息</a></li>" +
                    "<li><a href='/echo?msg=Hello'>回显消息示例</a></li>" +
                    "</ul>" +
                    "</body>" +
                    "</html>";
        }

        private String generateTimePage() {
            return "<html>" +
                    "<head><title>当前时间</title></head>" +
                    "<body>" +
                    "<h1>当前服务器时间</h1>" +
                    "<p>" + new Date() + "</p>" +
                    "<a href='/'>返回首页</a>" +
                    "</body>" +
                    "</html>";
        }

        private String generateInfoPage() {
            return "<html>" +
                    "<head><title>服务器信息</title></head>" +
                    "<body>" +
                    "<h1>服务器信息</h1>" +
                    "<ul>" +
                    "<li>Java版本: " + System.getProperty("java.version") + "</li>" +
                    "<li>操作系统: " + System.getProperty("os.name") + "</li>" +
                    "<li>服务器状态: " + (isRunning ? "运行中" : "已停止") + "</li>" +
                    "<li>可用处理器: " + Runtime.getRuntime().availableProcessors() + "</li>" +
                    "<li>空闲内存: " + Runtime.getRuntime().freeMemory() / (1024 * 1024) + " MB</li>" +
                    "<li>总内存: " + Runtime.getRuntime().totalMemory() / (1024 * 1024) + " MB</li>" +
                    "</ul>" +
                    "<a href='/'>返回首页</a>" +
                    "</body>" +
                    "</html>";
        }

        private String generateEchoPage(String message) {
            return "<html>" +
                    "<head><title>消息回显</title></head>" +
                    "<body>" +
                    "<h1>消息回显</h1>" +
                    "<p>您发送的消息是: <strong>" + message + "</strong></p>" +
                    "<form action='/echo' method='get'>" +
                    "<input type='text' name='msg' placeholder='输入消息'>" +
                    "<input type='submit' value='发送'>" +
                    "</form>" +
                    "<a href='/'>返回首页</a>" +
                    "</body>" +
                    "</html>";
        }
    }
}