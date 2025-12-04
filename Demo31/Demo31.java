package javaDemos.Demo31;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

// 图书类
class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private String isbn;
    private String title;
    private String author;
    private int stock;
    private int initialStock; // 初始库存，用于限制还书数量

    public Book(String isbn, String title, String author, int stock) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.stock = stock;
        this.initialStock = stock; // 记录初始库存
    }

    // Getters and Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getInitialStock() { return initialStock; }

    // 借书
    public boolean borrowBook() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }

    // 还书 - 限制不能超过初始库存
    public boolean returnBook() {
        if (stock < initialStock) {
            stock++;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("ISBN: %s, 书名: %s, 作者: %s, 库存: %d/%d",
                isbn, title, author, stock, initialStock);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}

// 借阅记录类
class BorrowRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String recordId;
    private String isbn;
    private String bookTitle;
    private String borrower;
    private Date borrowDate;
    private Date returnDate;
    private boolean returned;

    public BorrowRecord(String isbn, String bookTitle, String borrower) {
        this.recordId = UUID.randomUUID().toString();
        this.isbn = isbn;
        this.bookTitle = bookTitle;
        this.borrower = borrower;
        this.borrowDate = new Date();
        this.returned = false;
    }

    // 还书
    public void returnBook() {
        this.returnDate = new Date();
        this.returned = true;
    }

    // Getters
    public String getRecordId() { return recordId; }
    public String getIsbn() { return isbn; }
    public String getBookTitle() { return bookTitle; }
    public String getBorrower() { return borrower; }
    public Date getBorrowDate() { return borrowDate; }
    public Date getReturnDate() { return returnDate; }
    public boolean isReturned() { return returned; }

    @Override
    public String toString() {
        String status = returned ? "已归还" : "未归还";
        String returnInfo = returned ?
                String.format(", 归还时间: %s", returnDate) : "";
        return String.format("记录ID: %s, ISBN: %s, 书名: %s, 借阅人: %s, 借阅时间: %s%s, 状态: %s",
                recordId, isbn, bookTitle, borrower, borrowDate, returnInfo, status);
    }
}

// 图书管理系统类
public class Demo31 {
    private List<Book> books;
    private List<BorrowRecord> borrowRecords;
    private Scanner scanner;
    private static final String BOOKS_DATA_FILE = "books_data.dat";
    private static final String RECORDS_DATA_FILE = "borrow_records.dat";

    public Demo31() {
        books = new ArrayList<>();
        borrowRecords = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadDataFromFiles(); // 启动时从文件加载数据
    }

    public static void main(String[] args) {
        Demo31 system = new Demo31();
        system.run();
    }

    public void run() {
        while (true) {
            System.out.println("\n=== 图书管理系统 ===");
            System.out.println("1. 添加图书");
            System.out.println("2. 查看所有图书");
            System.out.println("3. 借书");
            System.out.println("4. 还书");
            System.out.println("5. 搜索图书");
            System.out.println("6. 查看借阅记录");
            System.out.println("7. 保存数据到文件");
            System.out.println("8. 从文件加载数据");
            System.out.println("9. 退出系统");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayAllBooks();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    searchBook();
                    break;
                case 6:
                    displayBorrowRecords();
                    break;
                case 7:
                    saveDataToFiles();
                    break;
                case 8:
                    loadDataFromFiles();
                    break;
                case 9:
                    saveDataToFiles(); // 退出前自动保存
                    System.out.println("感谢使用图书管理系统！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    // 添加图书
    private void addBook() {
        System.out.print("请输入ISBN编号: ");
        String isbn = scanner.nextLine();

        // 检查ISBN是否已存在
        if (findBookByIsbn(isbn) != null) {
            System.out.println("该ISBN编号的图书已存在！");
            return;
        }

        System.out.print("请输入书名: ");
        String title = scanner.nextLine();
        System.out.print("请输入作者: ");
        String author = scanner.nextLine();
        System.out.print("请输入库存数量: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        Book book = new Book(isbn, title, author, stock);
        books.add(book);
        System.out.println("图书添加成功！");
    }

    // 查看所有图书（按ISBN升序排列）
    private void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("当前没有图书数据！");
            return;
        }

        // 使用Comparator按ISBN升序排序
        List<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort(Comparator.comparing(Book::getIsbn));

        System.out.println("\n=== 所有图书信息（按ISBN升序排列） ===");
        System.out.printf("%-15s %-20s %-15s %s\n", "ISBN", "书名", "作者", "库存");
        System.out.println("------------------------------------------------------------");

        for (Book book : sortedBooks) {
            System.out.printf("%-15s %-20s %-15s %d/%d\n",
                    book.getIsbn(), book.getTitle(),
                    book.getAuthor(), book.getStock(), book.getInitialStock());
        }

        // 显示统计信息
        int totalBooks = books.size();
        int totalStock = books.stream().mapToInt(Book::getStock).sum();
        int totalInitialStock = books.stream().mapToInt(Book::getInitialStock).sum();
        System.out.printf("\n总计: %d 种图书，当前库存: %d/%d 本\n",
                totalBooks, totalStock, totalInitialStock);
    }

    // 借书
    private void borrowBook() {
        System.out.print("请输入要借阅的图书ISBN编号: ");
        String isbn = scanner.nextLine();

        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("未找到该ISBN编号的图书！");
            return;
        }

        System.out.print("请输入借阅人姓名: ");
        String borrower = scanner.nextLine();

        if (book.borrowBook()) {
            // 创建借阅记录
            BorrowRecord record = new BorrowRecord(isbn, book.getTitle(), borrower);
            borrowRecords.add(record);
            System.out.println("借书成功！");
            System.out.println("借阅记录ID: " + record.getRecordId());
            System.out.println("当前库存: " + book.getStock() + "/" + book.getInitialStock());
        } else {
            System.out.println("借书失败，库存不足！");
        }
    }

    // 还书 - 修复了可以无限还书的问题
    private void returnBook() {
        System.out.print("请输入借阅记录ID: ");
        String recordId = scanner.nextLine();

        // 查找借阅记录
        BorrowRecord record = findBorrowRecordById(recordId);
        if (record == null) {
            System.out.println("未找到该借阅记录！");
            return;
        }

        if (record.isReturned()) {
            System.out.println("该图书已经归还！");
            return;
        }

        // 查找对应的图书
        Book book = findBookByIsbn(record.getIsbn());
        if (book == null) {
            System.out.println("未找到对应的图书信息！");
            return;
        }

        // 执行还书操作
        if (book.returnBook()) {
            record.returnBook();
            System.out.println("还书成功！");
            System.out.println("当前库存: " + book.getStock() + "/" + book.getInitialStock());
        } else {
            System.out.println("还书失败！库存已达到初始数量，无法再归还。");
        }
    }

    // 搜索图书
    private void searchBook() {
        System.out.println("\n=== 搜索图书 ===");
        System.out.println("1. 按ISBN搜索");
        System.out.println("2. 按书名搜索");
        System.out.println("3. 按作者搜索");
        System.out.print("请选择搜索方式: ");

        int searchType = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        System.out.print("请输入搜索关键词: ");
        String keyword = scanner.nextLine();

        List<Book> searchResults = new ArrayList<>();

        switch (searchType) {
            case 1:
                // 按ISBN搜索
                searchResults = books.stream()
                        .filter(book -> book.getIsbn().contains(keyword))
                        .collect(Collectors.toList());
                break;
            case 2:
                // 按书名搜索
                searchResults = books.stream()
                        .filter(book -> book.getTitle().contains(keyword))
                        .collect(Collectors.toList());
                break;
            case 3:
                // 按作者搜索
                searchResults = books.stream()
                        .filter(book -> book.getAuthor().contains(keyword))
                        .collect(Collectors.toList());
                break;
            default:
                System.out.println("无效的搜索方式！");
                return;
        }

        if (searchResults.isEmpty()) {
            System.out.println("未找到匹配的图书！");
        } else {
            System.out.println("\n=== 搜索结果 ===");
            searchResults.forEach(System.out::println);
        }
    }

    // 查看借阅记录
    private void displayBorrowRecords() {
        if (borrowRecords.isEmpty()) {
            System.out.println("当前没有借阅记录！");
            return;
        }

        System.out.println("\n=== 借阅记录 ===");

        // 显示未归还的记录
        List<BorrowRecord> unreturnedRecords = borrowRecords.stream()
                .filter(record -> !record.isReturned())
                .collect(Collectors.toList());

        if (!unreturnedRecords.isEmpty()) {
            System.out.println("\n--- 未归还图书 ---");
            unreturnedRecords.forEach(System.out::println);
        }

        // 显示已归还的记录
        List<BorrowRecord> returnedRecords = borrowRecords.stream()
                .filter(BorrowRecord::isReturned)
                .collect(Collectors.toList());

        if (!returnedRecords.isEmpty()) {
            System.out.println("\n--- 已归还图书 ---");
            returnedRecords.forEach(System.out::println);
        }

        // 统计信息
        System.out.printf("\n总计: %d 条借阅记录 (未归还: %d, 已归还: %d)\n",
                borrowRecords.size(), unreturnedRecords.size(), returnedRecords.size());
    }

    // 根据ISBN查找图书
    private Book findBookByIsbn(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    // 根据记录ID查找借阅记录
    private BorrowRecord findBorrowRecordById(String recordId) {
        return borrowRecords.stream()
                .filter(record -> record.getRecordId().equals(recordId))
                .findFirst()
                .orElse(null);
    }

    // 保存所有数据到文件
    private void saveDataToFiles() {
        // 保存图书数据
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKS_DATA_FILE))) {
            oos.writeObject(books);
            System.out.println("图书数据已成功保存到文件！");
        } catch (IOException e) {
            System.out.println("保存图书数据时发生错误: " + e.getMessage());
        }

        // 保存借阅记录数据
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RECORDS_DATA_FILE))) {
            oos.writeObject(borrowRecords);
            System.out.println("借阅记录数据已成功保存到文件！");
        } catch (IOException e) {
            System.out.println("保存借阅记录数据时发生错误: " + e.getMessage());
        }
    }

    // 从文件加载所有数据
    @SuppressWarnings("unchecked")
    private void loadDataFromFiles() {
        // 加载图书数据
        File booksFile = new File(BOOKS_DATA_FILE);
        if (booksFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(BOOKS_DATA_FILE))) {
                books = (List<Book>) ois.readObject();
                System.out.println("图书数据已成功从文件加载！");
                System.out.println("加载了 " + books.size() + " 本图书");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("加载图书数据时发生错误: " + e.getMessage());
            }
        } else {
            System.out.println("图书数据文件不存在，将创建新的数据文件。");
            initializeSampleBooks(); // 初始化示例数据
        }

        // 加载借阅记录数据
        File recordsFile = new File(RECORDS_DATA_FILE);
        if (recordsFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(RECORDS_DATA_FILE))) {
                borrowRecords = (List<BorrowRecord>) ois.readObject();
                System.out.println("借阅记录数据已成功从文件加载！");
                System.out.println("加载了 " + borrowRecords.size() + " 条借阅记录");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("加载借阅记录数据时发生错误: " + e.getMessage());
            }
        } else {
            System.out.println("借阅记录数据文件不存在，将创建新的数据文件。");
        }
    }

    // 初始化一些示例图书数据
    private void initializeSampleBooks() {
        books.add(new Book("9787115428028", "Java核心技术 卷I", "Cay S. Horstmann", 5));
        books.add(new Book("9787115351531", "Effective Java", "Joshua Bloch", 3));
        books.add(new Book("9787302510117", "深入理解Java虚拟机", "周志明", 4));
        books.add(new Book("9787115546080", "Python编程从入门到实践", "Eric Matthes", 6));
        books.add(new Book("9787115275790", "算法导论", "Thomas H. Cormen", 2));
        System.out.println("示例图书数据初始化完成！");
    }
}