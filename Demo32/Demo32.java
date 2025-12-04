package javaDemos.Demo32;

import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// 银行账户类
class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String accountId;
    private final String userName;
    private double balance;

    public BankAccount(String accountId, String userName, double initialBalance) {
        this.accountId = accountId;
        this.userName = userName;
        this.balance = initialBalance;
    }

    // 存款方法 - 使用synchronized保证线程安全
    public synchronized boolean deposit(double amount, String user) {
        if (amount <= 0) {
            System.out.println(user + " 尝试存款: 金额必须大于0");
            return false;
        }
        balance += amount;
        System.out.println(user + " 成功存款 " + amount + " 到账户 " + accountId +
                " | 余额: " + balance + " | 时间: " + new Date());
        return true;
    }

    // 取款方法 - 使用synchronized保证线程安全
    public synchronized boolean withdraw(double amount, String user) {
        if (amount <= 0) {
            System.out.println(user + " 尝试取款: 金额必须大于0");
            return false;
        }
        if (amount > balance) {
            System.out.println(user + " 尝试取款 " + amount + " 从账户 " + accountId +
                    " | 余额不足! 当前余额: " + balance);
            return false;
        }
        balance -= amount;
        System.out.println(user + " 成功取款 " + amount + " 从账户 " + accountId +
                " | 余额: " + balance + " | 时间: " + new Date());
        return true;
    }

    // 查询余额方法
    public synchronized double getBalance(String user) {
        System.out.println(user + " 查询账户 " + accountId + " 余额: " + balance);
        return balance;
    }

    // Getters
    public String getAccountId() { return accountId; }
    public String getUserName() { return userName; }

    @Override
    public String toString() {
        return String.format("账户ID: %s, 用户名: %s, 余额: %.2f", accountId, userName, balance);
    }
}

// 银行管理系统类
class BankSystem {
    private final Map<String, BankAccount> accounts;
    private final String dataFile;
    private final Random random = new Random();

    public BankSystem(String dataFile) {
        this.dataFile = dataFile;
        this.accounts = new ConcurrentHashMap<>();
        loadAccountsFromFile();
    }

    // 创建账户
    public synchronized boolean createAccount(String accountId, String userName, double initialBalance) {
        if (accounts.containsKey(accountId)) {
            System.out.println("创建账户失败: 账户ID " + accountId + " 已存在");
            return false;
        }
        BankAccount account = new BankAccount(accountId, userName, initialBalance);
        accounts.put(accountId, account);
        saveAccountsToFile();
        System.out.println("成功创建账户: " + account);
        return true;
    }

    // 获取账户
    public BankAccount getAccount(String accountId) {
        return accounts.get(accountId);
    }

    // 存款操作
    public void deposit(String accountId, double amount, String user) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println(user + " 尝试存款: 账户 " + accountId + " 不存在");
            return;
        }
        if (account.deposit(amount, user)) {
            saveAccountsToFile();
        }
    }

    // 取款操作
    public void withdraw(String accountId, double amount, String user) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println(user + " 尝试取款: 账户 " + accountId + " 不存在");
            return;
        }
        if (account.withdraw(amount, user)) {
            saveAccountsToFile();
        }
    }

    // 查询余额
    public void checkBalance(String accountId, String user) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println(user + " 尝试查询: 账户 " + accountId + " 不存在");
            return;
        }
        account.getBalance(user);
    }

    // 保存账户信息到文件
    private synchronized void saveAccountsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            oos.writeObject(new HashMap<>(accounts));
            System.out.println("账户数据已保存到文件");
        } catch (IOException e) {
            System.err.println("保存账户数据失败: " + e.getMessage());
        }
    }

    // 从文件加载账户信息
    @SuppressWarnings("unchecked")
    private void loadAccountsFromFile() {
        File file = new File(dataFile);
        if (!file.exists()) {
            System.out.println("数据文件不存在，将创建新文件");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
            Map<String, BankAccount> loadedAccounts = (Map<String, BankAccount>) ois.readObject();
            accounts.clear();
            accounts.putAll(loadedAccounts);
            System.out.println("从文件加载了 " + accounts.size() + " 个账户");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("加载账户数据失败: " + e.getMessage());
        }
    }

    // 显示所有账户
    public void displayAllAccounts() {
        System.out.println("\n=== 所有账户信息 ===");
        if (accounts.isEmpty()) {
            System.out.println("没有账户存在");
            return;
        }
        accounts.values().forEach(System.out::println);
        System.out.println("==================\n");
    }

    // 获取随机账户ID（用于模拟多用户操作）
    public String getRandomAccountId() {
        if (accounts.isEmpty()) return null;
        List<String> accountIds = new ArrayList<>(accounts.keySet());
        return accountIds.get(random.nextInt(accountIds.size()));
    }
}

// 模拟用户操作的任务类
class UserOperationTask implements Runnable {
    private final BankSystem bankSystem;
    private final String userName;
    private final int operationCount;

    public UserOperationTask(BankSystem bankSystem, String userName, int operationCount) {
        this.bankSystem = bankSystem;
        this.userName = userName;
        this.operationCount = operationCount;
    }

    @Override
    public void run() {
        Random random = new Random();

        for (int i = 0; i < operationCount; i++) {
            try {
                // 随机选择账户进行操作
                String accountId = bankSystem.getRandomAccountId();
                if (accountId == null) {
                    System.out.println(userName + ": 没有可用账户进行操作");
                    break;
                }

                // 随机选择操作类型
                int operation = random.nextInt(3);
                double amount = random.nextInt(500) + 1; // 1-500的随机金额

                switch (operation) {
                    case 0:
                        bankSystem.deposit(accountId, amount, userName);
                        break;
                    case 1:
                        bankSystem.withdraw(accountId, amount, userName);
                        break;
                    case 2:
                        bankSystem.checkBalance(accountId, userName);
                        break;
                }

                // 随机休眠一段时间，模拟用户思考时间
                Thread.sleep(random.nextInt(1000) + 500);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                System.err.println(userName + " 操作出错: " + e.getMessage());
            }
        }

        System.out.println(userName + " 完成了所有操作");
    }
}

// 主测试类
public class Demo32 {
    public static void main(String[] args) {
        // 创建银行系统实例
        BankSystem bankSystem = new BankSystem("bank_accounts.dat");

        // 创建一些测试账户
        initializeTestAccounts(bankSystem);

        // 显示初始账户状态
        bankSystem.displayAllAccounts();

        // 创建线程池模拟多个用户同时操作
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // 创建5个不同的用户，每个用户执行3-5次操作
        String[] users = {"张三", "李四", "王五", "赵六", "钱七"};
        Random random = new Random();

        System.out.println("=== 开始模拟多用户并发操作 ===\n");

        // 提交用户任务
        for (String user : users) {
            int operationCount = random.nextInt(3) + 3; // 每个用户3-5次操作
            executor.submit(new UserOperationTask(bankSystem, user, operationCount));
        }

        // 关闭线程池并等待所有任务完成
        executor.shutdown();
        try {
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                System.out.println("等待超时，强制关闭线程池");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\n=== 所有用户操作完成 ===\n");

        // 显示最终账户状态
        bankSystem.displayAllAccounts();

        System.out.println("程序结束，账户数据已自动保存到文件");
    }

    // 初始化测试账户
    private static void initializeTestAccounts(BankSystem bankSystem) {
        bankSystem.createAccount("ACC001", "张三", 1000.0);
        bankSystem.createAccount("ACC002", "李四", 2000.0);
        bankSystem.createAccount("ACC003", "王五", 1500.0);
        bankSystem.createAccount("ACC004", "赵六", 3000.0);
        bankSystem.createAccount("ACC005", "钱七", 2500.0);
    }
}