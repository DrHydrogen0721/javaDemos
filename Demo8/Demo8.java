package javaDemos.Demo8;

import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", 名称: " + name + ", 价格: " + price;
    }
}

public class Demo8 {
    private static ArrayList<Product> productList = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 商品管理系统 ===");
            System.out.println("1. 添加商品");
            System.out.println("2. 查询所有商品");
            System.out.println("3. 根据ID查询商品");
            System.out.println("4. 删除商品");
            System.out.println("5. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    displayAllProducts();
                    break;
                case 3:
                    searchProductById(scanner);
                    break;
                case 4:
                    deleteProduct(scanner);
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

    public static void addProduct(Scanner scanner) {
        System.out.print("请输入商品名称：");
        String name = scanner.nextLine();
        System.out.print("请输入商品价格：");
        double price = scanner.nextDouble();

        Product product = new Product(nextId, name, price);
        productList.add(product);
        nextId++;

        System.out.println("商品添加成功！");
    }

    public static void displayAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("暂无商品信息！");
            return;
        }

        System.out.println("所有商品信息：");
        for (Product product : productList) {
            System.out.println(product);
        }
    }

    public static void searchProductById(Scanner scanner) {
        System.out.print("请输入要查询的商品ID：");
        int id = scanner.nextInt();

        for (Product product : productList) {
            if (product.getId() == id) {
                System.out.println("查询结果：" + product);
                return;
            }
        }

        System.out.println("未找到ID为 " + id + " 的商品！");
    }

    public static void deleteProduct(Scanner scanner) {
        System.out.print("请输入要删除的商品ID：");
        int id = scanner.nextInt();

        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                Product removedProduct = productList.remove(i);
                System.out.println("已删除商品：" + removedProduct);
                return;
            }
        }

        System.out.println("未找到ID为 " + id + " 的商品，删除失败！");
    }
}