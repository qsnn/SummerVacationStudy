package Arraylist_demo.StudentSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    public void studentMain() {
        ArrayList<StudentData> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        loop:while(true) {
            System.out.println("---------------欢迎来到qs学生管理系统---------------");
            System.out.println("1、添加学生");
            System.out.println("2、删除学生");
            System.out.println("3、修改学生");
            System.out.println("4、查询学生");
            System.out.println("5、退出");
            System.out.println("请输入您的选择：");
            String choice = sc.next();
            switch (choice) {
                case "1" -> {
                    addStudent(list);
                    break;
                }
                case "2" -> {
                    removeStudent(list);
                    break;
                }
                case "3" -> {
                    amendStudent(list);
                    break;
                }
                case "4" -> {
                    displayStudent(list);
                    break;
                }
                case "5" -> {
                   break loop;
                }
                default -> System.out.println("输入错误，请重新输入！");
            }
        }
    }

    public void addStudent(ArrayList<StudentData> list) {
        StudentData s = new StudentData();
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入id：");
        String id = sc.next();
        while(contains(list,id) >= 0){
            System.out.println("此id已存在，请重新输入：");
            id = sc.next();
        }
        s.setId(id);
        System.out.println("请输入姓名：");
        s.setName(sc.next());
        System.out.println("请输入年龄：");
        s.setAge(sc.nextInt());
        System.out.println("请输入地址：");
        s.setAddress(sc.next());
        list.add(s);
        System.out.println("添加成功！");
    }

    public void removeStudent(ArrayList<StudentData> list) {
        Scanner sc = new Scanner(System.in);
        String rid = sc.next();
        int index = contains(list,rid);
        if (index < 0) {
            System.out.println("该id不存在");
            return;
        }
        list.remove(index);
    }

    public void amendStudent(ArrayList<StudentData> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改的id");
        String aid = sc.next();
        int index = contains(list,aid);
        if(index < 0) {
            System.out.println("该id不存在");
            return;
        }
        list.get(index).display();
        System.out.println("请输入您要修改的信息类别");
        System.out.println("1、id");
        System.out.println("2、姓名");
        System.out.println("3、年龄");
        System.out.println("4、地址");
        System.out.println("5、全部修改");
        String choice = sc.next();
        switch (choice) {
            case "1" -> {
                System.out.println("这是原本的id：" + list.get(index).getId());
                System.out.print("请输入修改后的id：");
                list.get(index).setId(sc.next());
                System.out.println("修改成功！");
                break;
            }
            case "2" -> {
                System.out.println("这是原本的姓名：" + list.get(index).getName());
                System.out.print("请输入修改后的姓名：");
                list.get(index).setName(sc.next());
                System.out.println("修改成功！");
                break;
            }
            case "3" -> {
                System.out.println("这是原本的年龄：" + list.get(index).getAge());
                System.out.print("请输入修改后的年龄：");
                list.get(index).setAge(sc.nextInt());
                System.out.println("修改成功！");
                break;
            }
            case "4" -> {
                System.out.println("这是原本的地址：" + list.get(index).getAddress());
                System.out.print("请输入修改后的地址：");
                list.get(index).setAddress(sc.next());
                System.out.println("修改成功！");
                break;
            }
            case "5" -> {
                System.out.println("这是原本的id：" + list.get(index).getId());
                System.out.print("请输入修改后的id：");
                list.get(index).setId(sc.next());
                System.out.println("修改成功！");
                System.out.println("这是原本的姓名：" + list.get(index).getName());
                System.out.print("请输入修改后的姓名：");
                list.get(index).setName(sc.next());
                System.out.println("修改成功！");
                System.out.println("这是原本的年龄：" + list.get(index).getAge());
                System.out.print("请输入修改后的年龄：");
                list.get(index).setAge(sc.nextInt());
                System.out.println("修改成功！");
                System.out.println("这是原本的地址：" + list.get(index).getAddress());
                System.out.print("请输入修改后的地址：");
                list.get(index).setAddress(sc.next());
                System.out.println("修改成功！");
                break;
            }
            default -> System.out.println("输入错误！");
        }
    }

    public void displayStudent(ArrayList<StudentData> list) {
        System.out.println("id\t\tname\t\tage\t\taddress");
        for (int i = 0; i < list.size(); i++) {
            list.get(i).display();
        }
    }

    public int contains(ArrayList<StudentData> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            if(id.equals(list.get(i).getId())) {
                return i;
            }
        }
        return -1;
    }
}
