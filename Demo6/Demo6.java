package javaDemos.Demo6;

import java.util.*;

public class Demo6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String buffer;
        double a;
        double b;
        String op;
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, "+", "-", "*", "/");
        System.out.println("请输入一个数");
        while(true) {
            buffer = scanner.next();
            if("STOP".equals(buffer)) {
                return;
            } else {
                try {
                    a = Double.parseDouble(buffer);
                    break;
                } catch (Exception e) {
                    System.out.println("这不是一个数,请重新输入或者输入STOP结束运算");
                }
            }
        }
        while(true) {
            System.out.println("请选择运算符（+, -, *, /, 输入NEW将以一个新的数开始运算,输入STOP结束运算）");
            op = scanner.next();
            if("NEW".equals(op))
            {
                System.out.println("请输入一个新的数");
                while(true) {
                    buffer = scanner.next();
                    if("STOP".equals(buffer)) {
                        return;
                    } else {
                        try {
                            a = Double.parseDouble(buffer);
                            break;
                        } catch (Exception e) {
                            System.out.println("这不是一个数,请重新输入或者输入STOP结束运算");
                        }
                    }
                }
                continue;
            } else if ("STOP".equals(op)) {
                break;
            }else if(arrayList.contains(op)) {
                System.out.println("请输入另一个数");
                while(true) {
                    buffer = scanner.next();
                    if("STOP".equals(buffer)) {
                        return;
                    } else {
                        try {
                            b = Double.parseDouble(buffer);
                            break;
                        } catch (Exception e) {
                            System.out.println("这不是一个数,请重新输入或者输入STOP结束运算");
                        }
                    }
                }
                switch (op) {
                    case "+" -> {a = a + b;}
                    case "-" -> {a = a - b;}
                    case "*" -> {a = a * b;}
                    case "/" -> {
                        if(b == 0) {
                            System.out.println("0不能作为被除数");
                            continue;
                        } else {
                            a = a / b;
                        }
                    }
                }
                System.out.println("结果为" + a + ",该数可继续进行运算");
            } else {
                System.out.println("该指令不存在,请重新输入");
            }
        }
    }
}