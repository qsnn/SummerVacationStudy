package OopPremium.Student;

import java.util.Arrays;
import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        StudentData st1 = new StudentData("李华",18,"001");
        StudentData st2 = new StudentData("阿珍",16,"002");
        StudentData st3 = new StudentData("阿强",18,"003");
        StudentData st4 = new StudentData();
        StudentData[] arr = {st1,st2,st3,st4};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入ID号：");
        String id = sc.next();
        for (int i = 0; i < arr.length - 1; i++) {
            while(true){
                if (arr[i].getId().equals(id)) {
                    System.out.println("ID重复，请更换" );
                    System.out.println("请输入ID号：");
                    id = sc.next();
                    continue;
                }
                    break;
            }
        }
        st4.setId(id);
        System.out.println("请输入姓名：");
        sc = new Scanner(System.in);
        String name = sc.next();
        st4.setName(name);
        System.out.println("请输入年龄：");
        int age = sc.nextInt();
        st4.setAge(age);
        for(int i = 0; i < arr.length; i++) {
            System.out.println("ID：" + arr[i].getId());
            System.out.println("姓名：" + arr[i].getName());
            System.out.println("年龄：" + arr[i].getAge());
            System.out.println();
        }
        System.out.println("请输入你要删除的学生的ID");
        deleteID(arr);
        for(int i = 0; i < arr.length; i++) {
            System.out.println("ID：" + arr[i].getId());
            System.out.println("姓名：" + arr[i].getName());
            System.out.println("年龄：" + arr[i].getAge());
            System.out.println();
        }
    }
    public static void deleteID(StudentData data[]) {
        Scanner sc = new Scanner(System.in);
        String del = sc.next();
        for(int i = 0; i < data.length; i++) {
            if(del.equals(data[i].getId())) {
                data[i].delete();
            }
        }
    }
}
