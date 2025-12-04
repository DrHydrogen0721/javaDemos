package javaDemos.Demo28;

import java.util.*;

public class Demo28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Person对象排序演示 ===");
            System.out.println("1. 输入Person信息并排序");
            System.out.println("2. 按年龄升序排序");
            System.out.println("3. 按年龄降序排序");
            System.out.println("4. 按姓名排序");
            System.out.println("5. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    inputAndSortPersons(scanner);
                    break;
                case 2:
                    sortByAgeAscending(scanner);
                    break;
                case 3:
                    sortByAgeDescending(scanner);
                    break;
                case 4:
                    sortByName(scanner);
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

    public static void inputAndSortPersons(Scanner scanner) {
        List<Person> personList = new ArrayList<>();

        System.out.print("请输入要输入的Person个数：");
        int count = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        System.out.println("请输入" + count + "个Person的信息：");
        for (int i = 0; i < count; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("  姓名: ");
            String name = scanner.nextLine();
            System.out.print("  年龄: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            personList.add(new Person(name, age));
        }

        // 显示原始列表
        System.out.println("\n=== 原始Person列表 ===");
        printPersonList(personList);

        // 按年龄升序排序
        System.out.println("\n=== 按年龄升序排序 ===");
        List<Person> ageAscList = new ArrayList<>(personList);
        ageAscList.sort(new AgeAscendingComparator());
        printPersonList(ageAscList);

        // 按年龄降序排序
        System.out.println("\n=== 按年龄降序排序 ===");
        List<Person> ageDescList = new ArrayList<>(personList);
        ageDescList.sort(new AgeDescendingComparator());
        printPersonList(ageDescList);

        // 按姓名排序
        System.out.println("\n=== 按姓名排序 ===");
        List<Person> nameList = new ArrayList<>(personList);
        nameList.sort(new NameComparator());
        printPersonList(nameList);
    }

    public static void sortByAgeAscending(Scanner scanner) {
        List<Person> personList = createSamplePersons();

        System.out.println("\n=== 按年龄升序排序 (示例数据) ===");
        System.out.println("排序前:");
        printPersonList(personList);

        // 使用Comparator按年龄升序排序
        personList.sort(new AgeAscendingComparator());

        System.out.println("排序后:");
        printPersonList(personList);
    }

    public static void sortByAgeDescending(Scanner scanner) {
        List<Person> personList = createSamplePersons();

        System.out.println("\n=== 按年龄降序排序 (示例数据) ===");
        System.out.println("排序前:");
        printPersonList(personList);

        // 使用Comparator按年龄降序排序
        personList.sort(new AgeDescendingComparator());

        System.out.println("排序后:");
        printPersonList(personList);
    }

    public static void sortByName(Scanner scanner) {
        List<Person> personList = createSamplePersons();

        System.out.println("\n=== 按姓名排序 (示例数据) ===");
        System.out.println("排序前:");
        printPersonList(personList);

        // 使用Comparator按姓名排序
        personList.sort(new NameComparator());

        System.out.println("排序后:");
        printPersonList(personList);
    }

    // 创建示例Person列表
    public static List<Person> createSamplePersons() {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("张三", 25));
        persons.add(new Person("李四", 30));
        persons.add(new Person("王五", 22));
        persons.add(new Person("赵六", 28));
        persons.add(new Person("钱七", 35));
        return persons;
    }

    // 打印Person列表
    public static void printPersonList(List<Person> persons) {
        for (Person person : persons) {
            System.out.println(person);
        }
    }

    // Person类
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        @Override
        public String toString() {
            return String.format("姓名: %-6s 年龄: %2d", name, age);
        }
    }

    // 按年龄升序比较器
    static class AgeAscendingComparator implements Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return Integer.compare(p1.getAge(), p2.getAge());
        }
    }

    // 按年龄降序比较器
    static class AgeDescendingComparator implements Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return Integer.compare(p2.getAge(), p1.getAge());
        }
    }

    // 按姓名比较器
    static class NameComparator implements Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return p1.getName().compareTo(p2.getName());
        }
    }
}