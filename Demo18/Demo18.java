package javaDemos.Demo18;

import java.util.Scanner;

// 用户权限枚举
enum UserRole {
    // 枚举常量，包含角色名称和权限描述
    ADMIN("管理员", new String[]{
            "查看所有数据",
            "添加/修改/删除用户",
            "系统配置",
            "数据备份与恢复",
            "权限管理"
    }),

    USER("普通用户", new String[]{
            "查看个人数据",
            "修改个人信息",
            "使用基础功能",
            "提交申请"
    }),

    GUEST("访客", new String[]{
            "浏览公开信息",
            "查看系统介绍"
    });

    private final String roleName;
    private final String[] permissions;

    // 枚举构造函数
    UserRole(String roleName, String[] permissions) {
        this.roleName = roleName;
        this.permissions = permissions;
    }

    // 获取角色名称
    public String getRoleName() {
        return roleName;
    }

    // 获取权限列表
    public String[] getPermissions() {
        return permissions;
    }

    // 显示权限信息
    public void displayPermissions() {
        System.out.println("\n=== " + roleName + "权限 ===");
        System.out.println("角色: " + roleName);
        System.out.println("权限列表:");
        for (int i = 0; i < permissions.length; i++) {
            System.out.println((i + 1) + ". " + permissions[i]);
        }
    }
}

public class Demo18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 用户权限管理系统 ===");
            System.out.println("1. 查看管理员权限");
            System.out.println("2. 查看普通用户权限");
            System.out.println("3. 查看访客权限");
            System.out.println("4. 退出");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    UserRole.ADMIN.displayPermissions();
                    break;
                case 2:
                    UserRole.USER.displayPermissions();
                    break;
                case 3:
                    UserRole.GUEST.displayPermissions();
                    break;
                case 4:
                    System.out.println("感谢使用！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }
}