package javaDemos.Demo12;

public class Demo12 {
    public static void main(String[] args) {
        // 创建并启动第一个线程（输出数字）
        Thread numberThread = new Thread(new NumberPrinter());
        numberThread.start();

        // 创建并启动第二个线程（输出字母）
        Thread letterThread = new Thread(new LetterPrinter());
        letterThread.start();
    }
}

// 数字打印线程
class NumberPrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("数字线程: " + i);
            try {
                // 添加短暂延迟，使输出更清晰
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// 字母打印线程
class LetterPrinter implements Runnable {
    @Override
    public void run() {
        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("字母线程: " + c);
            try {
                // 添加短暂延迟，使输出更清晰
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}