package Arraylist_demo.Phone;

import java.util.ArrayList;
import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        ArrayList<Phone> list = new ArrayList<>();
        Scanner sc =   new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            Phone p = new Phone();
            System.out.println("请输入品牌：");
            p.setBrand(sc.next());
            System.out.println("请输入价格：");
            p.setPrice(sc.nextInt());
            list.add(p);
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println("品牌：" + list.get(i).getBrand());
            System.out.println("价格：" + list.get(i).getPrice());
        }
    }
}
