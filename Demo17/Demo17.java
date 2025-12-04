package javaDemos.Demo17;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Demo17 {
    // 共享缓冲区
    private static final Queue<Integer> buffer = new LinkedList<>();
    private static final int BUFFER_CAPACITY = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 生产者-消费者模型演示 ===");
        System.out.print("请输入生产者数量: ");
        int producerCount = scanner.nextInt();
        System.out.print("请输入消费者数量: ");
        int consumerCount = scanner.nextInt();
        System.out.print("请输入每个生产者生产的产品数量: ");
        int itemsPerProducer = scanner.nextInt();

        // 创建并启动生产者线程
        Thread[] producers = new Thread[producerCount];
        for (int i = 0; i < producerCount; i++) {
            producers[i] = new Thread(new Producer(i + 1, itemsPerProducer));
            producers[i].start();
        }

        // 创建并启动消费者线程
        Thread[] consumers = new Thread[consumerCount];
        for (int i = 0; i < consumerCount; i++) {
            consumers[i] = new Thread(new Consumer(i + 1));
            consumers[i].start();
        }

        // 等待所有生产者完成
        for (Thread producer : producers) {
            try {
                producer.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // 等待缓冲区为空，然后结束消费者
        while (true) {
            synchronized (buffer) {
                if (buffer.isEmpty()) {
                    // 通知所有消费者结束
                    Consumer.shutdown = true;
                    buffer.notifyAll();
                    break;
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // 等待所有消费者完成
        for (Thread consumer : consumers) {
            try {
                consumer.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("所有生产者和消费者已完成工作，程序结束。");
        scanner.close();
    }

    // 生产者类
    static class Producer implements Runnable {
        private final int id;
        private final int itemsToProduce;

        public Producer(int id, int itemsToProduce) {
            this.id = id;
            this.itemsToProduce = itemsToProduce;
        }

        @Override
        public void run() {
            for (int i = 1; i <= itemsToProduce; i++) {
                try {
                    produce(i);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("生产者 " + id + " 已完成生产 " + itemsToProduce + " 个产品");
        }

        private void produce(int item) throws InterruptedException {
            synchronized (buffer) {
                // 如果缓冲区已满，等待
                while (buffer.size() == BUFFER_CAPACITY) {
                    System.out.println("缓冲区已满，生产者 " + id + " 等待中...");
                    buffer.wait();
                }

                // 生产产品并放入缓冲区
                buffer.offer(item);
                System.out.println("生产者 " + id + " 生产: " + item + " | 缓冲区大小: " + buffer.size());

                // 通知等待的消费者
                buffer.notifyAll();
            }

            // 模拟生产时间
            Thread.sleep((long) (Math.random() * 1000));
        }
    }

    // 消费者类
    static class Consumer implements Runnable {
        private final int id;
        public static volatile boolean shutdown = false;

        public Consumer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            while (!shutdown) {
                try {
                    consume();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("消费者 " + id + " 已结束工作");
        }

        private void consume() throws InterruptedException {
            synchronized (buffer) {
                // 如果缓冲区为空且未收到关闭信号，等待
                while (buffer.isEmpty() && !shutdown) {
                    System.out.println("缓冲区为空，消费者 " + id + " 等待中...");
                    buffer.wait();
                }

                // 如果收到关闭信号且缓冲区为空，退出
                if (shutdown && buffer.isEmpty()) {
                    return;
                }

                // 从缓冲区消费产品
                Integer item = buffer.poll();
                if (item != null) {
                    System.out.println("消费者 " + id + " 消费: " + item + " | 缓冲区大小: " + buffer.size());

                    // 通知等待的生产者
                    buffer.notifyAll();
                }
            }

            // 模拟消费时间
            Thread.sleep((long) (Math.random() * 1000));
        }
    }
}