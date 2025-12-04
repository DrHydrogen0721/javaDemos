package javaDemos.Demo30;

import java.util.*;
import java.util.stream.Collectors;

// 抽象员工类
abstract class Employee {
    protected String employeeId;
    protected String name;
    protected double baseSalary;

    public Employee(String employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // 抽象方法：计算实际工资
    public abstract double calculateSalary();

    // 具体方法：获取员工信息
    public String getEmployeeInfo() {
        return String.format("ID: %s, 姓名: %s, 基础工资: %.2f",
                employeeId, name, baseSalary);
    }

    // 获取员工详细信息（包含实际工资）
    public String getEmployeeDetails() {
        return String.format("%s, 实际工资: %.2f", getEmployeeInfo(), calculateSalary());
    }

    // Getters
    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // 重写equals和hashCode方法
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return Objects.equals(employeeId, employee.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}

// 全职员工类
class FullTimeEmployee extends Employee {
    private double performanceBonus;

    public FullTimeEmployee(String employeeId, String name, double baseSalary, double performanceBonus) {
        super(employeeId, name, baseSalary);
        this.performanceBonus = performanceBonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + performanceBonus;
    }

    @Override
    public String getEmployeeInfo() {
        return String.format("%s, 绩效奖金: %.2f", super.getEmployeeInfo(), performanceBonus);
    }

    public double getPerformanceBonus() { return performanceBonus; }
}

// 兼职员工类
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String employeeId, String name, double baseSalary,
                            double hourlyRate, int hoursWorked) {
        super(employeeId, name, baseSalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String getEmployeeInfo() {
        return String.format("%s, 时薪: %.2f, 工作小时: %d",
                super.getEmployeeInfo(), hourlyRate, hoursWorked);
    }

    public double getHourlyRate() { return hourlyRate; }
    public int getHoursWorked() { return hoursWorked; }
}

// 销售员类
class SalesEmployee extends Employee {
    private double salesAmount;
    private static final double COMMISSION_RATE = 0.05; // 5%提成

    public SalesEmployee(String employeeId, String name, double baseSalary, double salesAmount) {
        super(employeeId, name, baseSalary);
        this.salesAmount = salesAmount;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (salesAmount * COMMISSION_RATE);
    }

    @Override
    public String getEmployeeInfo() {
        return String.format("%s, 销售额: %.2f, 提成比例: %.1f%%",
                super.getEmployeeInfo(), salesAmount, COMMISSION_RATE * 100);
    }

    public double getSalesAmount() { return salesAmount; }
    public double getCommissionRate() { return COMMISSION_RATE; }
}

// 公司类
class Company {
    private List<Employee> employees;
    private String companyName;

    public Company(String companyName) {
        this.companyName = companyName;
        this.employees = new ArrayList<>();
    }

    // 添加员工
    public boolean addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            System.out.println("员工ID已存在，添加失败！");
            return false;
        }
        employees.add(employee);
        System.out.println("员工添加成功！");
        return true;
    }

    // 删除员工
    public boolean removeEmployee(String employeeId) {
        Employee employeeToRemove = findEmployeeById(employeeId);
        if (employeeToRemove != null) {
            employees.remove(employeeToRemove);
            System.out.println("员工删除成功！");
            return true;
        }
        System.out.println("未找到该员工，删除失败！");
        return false;
    }

    // 根据ID查找员工
    private Employee findEmployeeById(String employeeId) {
        return employees.stream()
                .filter(e -> e.getEmployeeId().equals(employeeId))
                .findFirst()
                .orElse(null);
    }

    // 计算所有员工的总工资（使用多态）
    public double calculateTotalSalary() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    // 按工资从低到高排序显示所有员工信息
    public void displayEmployeesSortedBySalary() {
        if (employees.isEmpty()) {
            System.out.println("公司暂无员工！");
            return;
        }

        // 使用Collections.sort()进行排序
        List<Employee> sortedEmployees = new ArrayList<>(employees);
        Collections.sort(sortedEmployees,
                Comparator.comparingDouble(Employee::calculateSalary));

        System.out.println("\n=== 员工信息（按工资升序排列） ===");
        sortedEmployees.forEach(employee ->
                System.out.println(employee.getEmployeeDetails()));
    }

    // 找出工资最高的员工（使用Stream API）
    public Optional<Employee> findHighestPaidEmployee() {
        return employees.stream()
                .max(Comparator.comparingDouble(Employee::calculateSalary));
    }

    // 找出工资最低的员工（使用Stream API）
    public Optional<Employee> findLowestPaidEmployee() {
        return employees.stream()
                .min(Comparator.comparingDouble(Employee::calculateSalary));
    }

    // 显示工资统计信息（使用Stream API）
    public void displaySalaryStatistics() {
        if (employees.isEmpty()) {
            System.out.println("公司暂无员工，无法统计！");
            return;
        }

        DoubleSummaryStatistics stats = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .summaryStatistics();

        System.out.println("\n=== 工资统计信息 ===");
        System.out.printf("员工总数: %d\n", stats.getCount());
        System.out.printf("总工资支出: %.2f\n", stats.getSum());
        System.out.printf("平均工资: %.2f\n", stats.getAverage());
        System.out.printf("最高工资: %.2f\n", stats.getMax());
        System.out.printf("最低工资: %.2f\n", stats.getMin());
    }

    // 按员工类型分组统计（使用Stream API）
    public void displayEmployeesByType() {
        Map<String, List<Employee>> employeesByType = employees.stream()
                .collect(Collectors.groupingBy(employee -> {
                    if (employee instanceof FullTimeEmployee) return "全职员工";
                    if (employee instanceof PartTimeEmployee) return "兼职员工";
                    if (employee instanceof SalesEmployee) return "销售员";
                    return "其他";
                }));

        System.out.println("\n=== 按员工类型分组 ===");
        employeesByType.forEach((type, empList) -> {
            System.out.printf("%s (%d人):\n", type, empList.size());
            empList.forEach(emp ->
                    System.out.println("  " + emp.getEmployeeDetails()));
        });
    }

    // 显示所有员工信息
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("公司暂无员工！");
            return;
        }

        System.out.println("\n=== 所有员工信息 ===");
        employees.forEach(employee ->
                System.out.println(employee.getEmployeeDetails()));
    }

    // Getters
    public List<Employee> getEmployees() { return employees; }
    public String getCompanyName() { return companyName; }
}

// 主测试类
public class Demo30 {
    private static Company company;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        company = new Company("ABC科技有限公司");

        // 添加一些示例员工
        initializeSampleEmployees();

        runMenuSystem();
    }

    private static void initializeSampleEmployees() {
        company.addEmployee(new FullTimeEmployee("FT001", "张三", 8000, 2000));
        company.addEmployee(new PartTimeEmployee("PT001", "李四", 0, 50, 80));
        company.addEmployee(new SalesEmployee("SE001", "王五", 5000, 100000));
        company.addEmployee(new FullTimeEmployee("FT002", "赵六", 10000, 3000));
        company.addEmployee(new PartTimeEmployee("PT002", "钱七", 0, 60, 60));
    }

    private static void runMenuSystem() {
        while (true) {
            System.out.println("\n=== 员工工资管理系统 ===");
            System.out.println("1. 添加员工");
            System.out.println("2. 删除员工");
            System.out.println("3. 显示所有员工");
            System.out.println("4. 按工资排序显示员工");
            System.out.println("5. 查找工资最高/最低员工");
            System.out.println("6. 显示工资统计信息");
            System.out.println("7. 按员工类型分组显示");
            System.out.println("8. 计算总工资支出");
            System.out.println("9. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    removeEmployee();
                    break;
                case 3:
                    company.displayAllEmployees();
                    break;
                case 4:
                    company.displayEmployeesSortedBySalary();
                    break;
                case 5:
                    findSalaryExtremes();
                    break;
                case 6:
                    company.displaySalaryStatistics();
                    break;
                case 7:
                    company.displayEmployeesByType();
                    break;
                case 8:
                    calculateTotalSalary();
                    break;
                case 9:
                    System.out.println("感谢使用员工工资管理系统！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private static void addEmployee() {
        System.out.println("\n选择员工类型:");
        System.out.println("1. 全职员工");
        System.out.println("2. 兼职员工");
        System.out.println("3. 销售员");
        System.out.print("请选择: ");

        int type = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        System.out.print("请输入员工ID: ");
        String id = scanner.nextLine();
        System.out.print("请输入员工姓名: ");
        String name = scanner.nextLine();

        Employee employee = null;

        switch (type) {
            case 1:
                System.out.print("请输入基础工资: ");
                double baseSalary1 = scanner.nextDouble();
                System.out.print("请输入绩效奖金: ");
                double bonus = scanner.nextDouble();
                employee = new FullTimeEmployee(id, name, baseSalary1, bonus);
                break;
            case 2:
                System.out.print("请输入时薪: ");
                double hourlyRate = scanner.nextDouble();
                System.out.print("请输入工作小时数: ");
                int hours = scanner.nextInt();
                employee = new PartTimeEmployee(id, name, 0, hourlyRate, hours);
                break;
            case 3:
                System.out.print("请输入基础工资: ");
                double baseSalary3 = scanner.nextDouble();
                System.out.print("请输入销售额: ");
                double sales = scanner.nextDouble();
                employee = new SalesEmployee(id, name, baseSalary3, sales);
                break;
            default:
                System.out.println("无效的员工类型！");
                return;
        }

        company.addEmployee(employee);
    }

    private static void removeEmployee() {
        System.out.print("请输入要删除的员工ID: ");
        String id = scanner.nextLine();
        company.removeEmployee(id);
    }

    private static void findSalaryExtremes() {
        Optional<Employee> highest = company.findHighestPaidEmployee();
        Optional<Employee> lowest = company.findLowestPaidEmployee();

        System.out.println("\n=== 工资极端值 ===");
        highest.ifPresentOrElse(
                employee -> System.out.println("工资最高的员工: " + employee.getEmployeeDetails()),
                () -> System.out.println("没有找到工资最高的员工")
        );

        lowest.ifPresentOrElse(
                employee -> System.out.println("工资最低的员工: " + employee.getEmployeeDetails()),
                () -> System.out.println("没有找到工资最低的员工")
        );
    }

    private static void calculateTotalSalary() {
        double total = company.calculateTotalSalary();
        System.out.printf("\n公司总工资支出: %.2f\n", total);
    }
}