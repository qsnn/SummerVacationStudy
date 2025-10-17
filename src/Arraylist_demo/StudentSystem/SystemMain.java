package Arraylist_demo.StudentSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class SystemMain {
    public static void main(String[] args) {
        ArrayList<UserData> users = new ArrayList<>();
        ArrayList<StudentSystem> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        loop:while (true) {
            System.out.println("----------qs学生操作系统登录注册界面----------");
            System.out.println("1、登录");
            System.out.println("2、注册");
            System.out.println("3、忘记密码");
            System.out.println("4、退出");
            System.out.print("请输入您的选择：");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":{
                    login(users,students);
                    break;
                }
                case "2":{
                    register(users,students);
                    break;
                }
                case "3":{
                    iForgot(users);
                    break;
                }
                case "4":{
                    break loop;
                }
                default:break;
            }
        }
    }

    public static void login(ArrayList<UserData> users, ArrayList<StudentSystem> students) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入您的账号：");
        String username = sc.nextLine();
        int index = containsUser(users, username);
        if(index == -1) {
            System.out.println("用户不存在！");
            return;
        }
        System.out.print("请输入您的密码：");
        String password = sc.nextLine();
        if(!password.equals(users.get(index).getPassword())) {
            System.out.println("密码错误！");
            return;
        }
        System.out.println("登录成功！");
        students.get(index).studentMain();
    }

    public static void register(ArrayList<UserData> users,ArrayList<StudentSystem> students) {
        System.out.print("用户名(3-15位数字加字母组合)：");
        Scanner sc = new Scanner(System.in);
        String username = sc.nextLine();
        if(containsUser(users, username) >= 0){
            System.out.println("该用户名已存在！");
            return;
        }
        if(username.length() < 3 || username.length() > 15) {
            System.out.println("长度错误！");
            return;
        }
        int count = 0;
        for (int i = 0; i < username.length(); i++) {
            if(username.charAt(i) >= 'a' && username.charAt(i) <= 'z') {
                count++;
            }
            else if(username.charAt(i) >= 'A' && username.charAt(i) <= 'Z') {
                count++;
            }
        }
        if(count == 0) {
            System.out.println("必须要有字母！");
            return;
        }
        System.out.print("密码：");
        String password = sc.nextLine();
        System.out.print("确认密码：");
        String passwordCheck = sc.nextLine();
        if(!password.equals(passwordCheck)) {
            System.out.println("两次密码不相同！");
            return;
        }
        System.out.print("身份证：");
        String idCardNumber = sc.nextLine();
        if(idCardNumber.length() != 18) {
            System.out.println("身份证号码长度必须为18位！");
            return;
        }
        if(idCardNumber.charAt(0) == 0){
            System.out.println("身份证号码第一位不能为0！");
        }
        for(int i = 0; i < 17; i++) {
            if(idCardNumber.charAt(i) < '0' || idCardNumber.charAt(i) > '9') {
                System.out.println("请输入正确的身份证号码！");
                return;
            }
        }
        if((idCardNumber.charAt(17)  < '0' || idCardNumber.charAt(17) > '9') && idCardNumber.charAt(17) != 'x' && idCardNumber.charAt(17) != 'X') {
            System.out.println("请输入正确的身份证号码！");
            return;
        }
        System.out.print("手机号：");
        String phoneNumber = sc.nextLine();
        if(phoneNumber.length() != 11) {
            System.out.println("请输入正确的手机号格式！");
            return;
        }
        if (phoneNumber.charAt(0) == '0'){
            System.out.println("请输入正确的手机号格式！");
            return;
        }
        for (int i = 0; i < 11; i++) {
            if(phoneNumber.charAt(i) < '0' || phoneNumber.charAt(i) > '9') {
                System.out.println("请输入正确的手机号格式！");
                return;
            }
        }
        System.out.println("注册成功！");
        UserData u = new UserData(username,password,idCardNumber,phoneNumber);
        users.add(u);
        StudentSystem s = new StudentSystem();
        students.add(s);
    }

    public static void iForgot(ArrayList<UserData> users) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String username = sc.nextLine();
        int index = containsUser(users, username);
        if(index == -1) {
            System.out.println("未注册");
            return;
        }
        System.out.println("请输入身份证号");
        String idCardNumber = sc.nextLine();
        System.out.println("请输入手机号");
        String phoneNumber = sc.nextLine();
        if(!idCardNumber.equals(users.get(index).getIdCardNumber())) {
            System.out.println("信息错误！");
            return;
        }
        if(phoneNumber.equals(users.get(index).getPhoneNumber())) {
            System.out.println("信息错误！");
            return;
        }
        System.out.print("请输入修改后的密码：");
        String password = sc.nextLine();
        users.get(index).setPassword(password);
        System.out.println("修改成功！");
    }

    public static int containsUser(ArrayList<UserData> users, String username) {
        for (int i = 0; i < users.size(); i++) {
            if (username.equals(users.get(i).getUsername())) {
                return i;
            }
        }
        return -1;
    }
}
