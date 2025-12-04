package javaDemos.Demo25;

import java.util.concurrent.*;
import java.util.*;

public class Demo25 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 线程池演示程序 ===");
            System.out.println("1. 创建固定大小线程池");
            System.out.println("2. 创建缓存线程池");
            System.out.println("3. 创建单线程线程池");
            System.out.println("4. 创建定时任务线程池");
            System.out.println("5. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    createFixedThreadPool(scanner);
                    break;
                case 2:
                    createCachedThreadPool(scanner);
                    break;
                case 3:
                    createSingleThreadPool(scanner);
                    break;
                case 4:
                    createScheduledThreadPool(scanner);
                    break;
                case 5:
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    // 创建固定大小线程池
    public static void createFixedThreadPool(Scanner scanner) {
        System.out.print("请输入线程池大小（默认5）: ");
        String sizeInput = scanner.nextLine();
        int poolSize = sizeInput.isEmpty() ? 5 : Integer.parseInt(sizeInput);

        System.out.print("请输入任务数量（默认10）: ");
        String taskInput = scanner.nextLine();
        int taskCount = taskInput.isEmpty() ? 10 : Integer.parseInt(taskInput);

        System.out.println("创建固定大小线程池，大小: " + poolSize);
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);

        executeTasks(executor, taskCount, "固定大小线程池");
    }

    // 创建缓存线程池
    public static void createCachedThreadPool(Scanner scanner) {
        System.out.print("请输入任务数量（默认10）: ");
        String taskInput = scanner.nextLine();
        int taskCount = taskInput.isEmpty() ? 10 : Integer.parseInt(taskInput);

        System.out.println("创建缓存线程池");
        ExecutorService executor = Executors.newCachedThreadPool();

        executeTasks(executor, taskCount, "缓存线程池");
    }

    // 创建单线程线程池
    public static void createSingleThreadPool(Scanner scanner) {
        System.out.print("请输入任务数量（默认10）: ");
        String taskInput = scanner.nextLine();
        int taskCount = taskInput.isEmpty() ? 10 : Integer.parseInt(taskInput);

        System.out.println("创建单线程线程池");
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executeTasks(executor, taskCount, "单线程线程池");
    }

    // 创建定时任务线程池
    public static void createScheduledThreadPool(Scanner scanner) {
        System.out.print("请输入线程池大小（默认3）: ");
        String sizeInput = scanner.nextLine();
        int poolSize = sizeInput.isEmpty() ? 3 : Integer.parseInt(sizeInput);

        System.out.println("创建定时任务线程池，大小: " + poolSize);
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(poolSize);

        executeScheduledTasks(executor);
    }

    // 执行普通任务
    public static void executeTasks(ExecutorService executor, int taskCount, String poolType) {
        System.out.println("\n=== 开始执行 " + taskCount + " 个任务 ===");

        List<Future<String>> futures = new ArrayList<>();

        // 提交任务
        for (int i = 1; i <= taskCount; i++) {
            final int taskId = i;
            Future<String> future = executor.submit(() -> {
                String threadName = Thread.currentThread().getName();
                System.out.println("任务 " + taskId + " 开始执行，线程: " + threadName);

                // 模拟任务执行时间
                int sleepTime = ThreadLocalRandom.current().nextInt(1000, 3000);
                Thread.sleep(sleepTime);

                String result = "任务 " + taskId + " 完成，执行时间: " + sleepTime + "ms，线程: " + threadName;
                System.out.println(result);
                return result;
            });

            futures.add(future);
        }

        // 关闭线程池，不再接受新任务
        executor.shutdown();

        try {
            // 等待所有任务完成，最多等待1分钟
            boolean terminated = executor.awaitTermination(1, TimeUnit.MINUTES);
            if (terminated) {
                System.out.println("\n所有任务已完成！");
            } else {
                System.out.println("\n等待超时，部分任务可能仍在执行");
            }

            // 显示任务结果
            System.out.println("\n=== 任务执行结果 ===");
            for (int i = 0; i < futures.size(); i++) {
                try {
                    String result = futures.get(i).get();
                    System.out.println(result);
                } catch (Exception e) {
                    System.out.println("任务 " + (i + 1) + " 执行失败: " + e.getMessage());
                }
            }

            System.out.println("\n线程池统计:");
            System.out.println("线程池类型: " + poolType);
            System.out.println("总任务数: " + taskCount);

        } catch (InterruptedException e) {
            System.out.println("等待任务完成时被中断: " + e.getMessage());
            executor.shutdownNow();
        }
    }

    // 执行定时任务
    public static void executeScheduledTasks(ScheduledExecutorService executor) {
        System.out.println("\n=== 开始执行定时任务 ===");

        // 延迟执行一次
        ScheduledFuture<?> future1 = executor.schedule(() -> {
            System.out.println("延迟任务执行 - 当前时间: " + new Date() + "，线程: " + Thread.currentThread().getName());
            return "延迟任务完成";
        }, 2, TimeUnit.SECONDS);

        // 固定延迟执行（任务结束后开始计算延迟）
        ScheduledFuture<?> future2 = executor.scheduleWithFixedDelay(() -> {
            System.out.println("固定延迟任务执行 - 当前时间: " + new Date() + "，线程: " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // 模拟任务执行时间
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, 1, 3, TimeUnit.SECONDS);

        // 固定速率执行（不管任务是否完成，按固定速率执行）
        ScheduledFuture<?> future3 = executor.scheduleAtFixedRate(() -> {
            System.out.println("固定速率任务执行 - 当前时间: " + new Date() + "，线程: " + Thread.currentThread().getName());
            try {
                Thread.sleep(500); // 模拟任务执行时间
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, 1, 2, TimeUnit.SECONDS);

        // 等待一段时间后关闭线程池
        executor.schedule(() -> {
            System.out.println("\n=== 准备关闭定时任务线程池 ===");
            executor.shutdown();

            // 尝试取消正在执行的任务
            future2.cancel(true);
            future3.cancel(true);

            try {
                boolean terminated = executor.awaitTermination(5, TimeUnit.SECONDS);
                if (terminated) {
                    System.out.println("定时任务线程池已关闭");
                } else {
                    System.out.println("等待超时，强制关闭线程池");
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                System.out.println("等待关闭时被中断");
                executor.shutdownNow();
            }
        }, 10, TimeUnit.SECONDS);

        try {
            // 等待第一个延迟任务完成
            String result1 = (String) future1.get();
            System.out.println("\n延迟任务结果: " + result1);
        } catch (Exception e) {
            System.out.println("延迟任务执行失败: " + e.getMessage());
        }
    }

    // 任务类
    static class SimpleTask implements Callable<String> {
        private final int taskId;

        public SimpleTask(int taskId) {
            this.taskId = taskId;
        }

        @Override
        public String call() throws Exception {
            String threadName = Thread.currentThread().getName();
            System.out.println("任务 " + taskId + " 开始执行，线程: " + threadName);

            // 模拟任务执行时间
            int sleepTime = ThreadLocalRandom.current().nextInt(1000, 3000);
            Thread.sleep(sleepTime);

            String result = "任务 " + taskId + " 完成，执行时间: " + sleepTime + "ms，线程: " + threadName;
            System.out.println(result);
            return result;
        }
    }
}