package javaDemos.Demo19;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Scanner;

public class Demo19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 类信息反射查看器 ===");
            System.out.println("1. 查看String类的信息");
            System.out.println("2. 查看ArrayList类的信息");
            System.out.println("3. 查看Student类的信息");
            System.out.println("4. 查看当前类信息");
            System.out.println("5. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    getClassInfo("java.lang.String");
                    break;
                case 2:
                    getClassInfo("java.util.ArrayList");
                    break;
                case 3:
                    // 直接使用Student类的Class对象
                    getClassInfo(Student.class);
                    break;
                case 4:
                    getClassInfo(Demo19.class);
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

    // 重载方法：直接使用Class对象
    public static void getClassInfo(Class<?> clazz) {
        // 显示类的基本信息
        displayClassInfo(clazz);

        // 显示类的构造方法
        displayConstructors(clazz);

        // 显示类的所有方法
        displayMethods(clazz);

        // 显示类的所有属性
        displayFields(clazz);
    }

    // 保留原有的字符串版本，用于其他选项
    public static void getClassInfo(String className) {
        try {
            // 加载类
            Class<?> clazz = Class.forName(className);
            getClassInfo(clazz);
        } catch (ClassNotFoundException e) {
            System.out.println("未找到类: " + className);
            System.out.println("请确保类名正确且包含完整的包名。");
        } catch (Exception e) {
            System.out.println("获取类信息时发生错误: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 显示类的基本信息
    private static void displayClassInfo(Class<?> clazz) {
        System.out.println("\n=== 类基本信息 ===");
        System.out.println("类名: " + clazz.getName());
        System.out.println("简单类名: " + clazz.getSimpleName());
        System.out.println("规范类名: " + clazz.getCanonicalName());

        // 显示修饰符
        int modifiers = clazz.getModifiers();
        System.out.println("修饰符: " + Modifier.toString(modifiers));

        // 显示父类
        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null) {
            System.out.println("父类: " + superClass.getName());
        }

        // 显示实现的接口
        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length > 0) {
            System.out.println("实现的接口:");
            for (Class<?> interfaceClass : interfaces) {
                System.out.println("  - " + interfaceClass.getName());
            }
        }
    }

    // 显示类的构造方法
    private static void displayConstructors(Class<?> clazz) {
        System.out.println("\n=== 构造方法列表 ===");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();

        if (constructors.length == 0) {
            System.out.println("该类没有声明任何构造方法。");
            return;
        }

        for (Constructor<?> constructor : constructors) {
            // 构造方法修饰符
            String modifiers = Modifier.toString(constructor.getModifiers());

            // 构造方法名
            String constructorName = clazz.getSimpleName();

            // 参数列表
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            StringBuilder params = new StringBuilder();
            for (int i = 0; i < parameterTypes.length; i++) {
                if (i > 0) params.append(", ");
                params.append(parameterTypes[i].getSimpleName());
            }

            System.out.printf("%s %s(%s)%n",
                    modifiers, constructorName, params.toString());
        }

        System.out.println("总构造方法数: " + constructors.length);
    }

    // 显示类的所有方法
    private static void displayMethods(Class<?> clazz) {
        System.out.println("\n=== 方法列表 ===");
        Method[] methods = clazz.getDeclaredMethods();

        if (methods.length == 0) {
            System.out.println("该类没有声明任何方法。");
            return;
        }

        for (Method method : methods) {
            // 方法修饰符
            String modifiers = Modifier.toString(method.getModifiers());

            // 返回类型
            String returnType = method.getReturnType().getSimpleName();

            // 方法名
            String methodName = method.getName();

            // 参数列表
            Class<?>[] parameterTypes = method.getParameterTypes();
            StringBuilder params = new StringBuilder();
            for (int i = 0; i < parameterTypes.length; i++) {
                if (i > 0) params.append(", ");
                params.append(parameterTypes[i].getSimpleName());
            }

            System.out.printf("%s %s %s(%s)%n",
                    modifiers, returnType, methodName, params.toString());
        }

        System.out.println("总方法数: " + methods.length);
    }

    // 显示类的所有属性
    private static void displayFields(Class<?> clazz) {
        System.out.println("\n=== 属性列表 ===");
        Field[] fields = clazz.getDeclaredFields();

        if (fields.length == 0) {
            System.out.println("该类没有声明任何属性。");
            return;
        }

        for (Field field : fields) {
            // 属性修饰符
            String modifiers = Modifier.toString(field.getModifiers());

            // 属性类型
            String fieldType = field.getType().getSimpleName();

            // 属性名
            String fieldName = field.getName();

            System.out.printf("%s %s %s%n",
                    modifiers, fieldType, fieldName);
        }

        System.out.println("总属性数: " + fields.length);
    }
}

// 独立的Student类，放在同一个文件中
class Student {
    private String name;
    private int age;

    // 无参构造方法
    public Student() {
        this.age = 18; // 默认年龄
    }

    // 通过姓名构造，年龄默认18
    public Student(String name) {
        this.name = name;
        this.age = 18; // 默认年龄
    }

    // 通过姓名和年龄构造
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 姓名的getter
    public String getName() {
        return name;
    }

    // 姓名的setter
    public void setName(String name) {
        this.name = name;
    }

    // 年龄的getter
    public int getAge() {
        return age;
    }

    // 年龄的setter
    public void setAge(int age) {
        this.age = age;
    }

    // sayHello方法
    public String sayHello() {
        return "你好，我是" + name + "，今年" + age + "岁";
    }
}