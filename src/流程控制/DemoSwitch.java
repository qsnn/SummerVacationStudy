package 流程控制;

import java.util.Arrays;
import java.util.Scanner;

public class DemoSwitch
{
    public static void main(String[] args)
    {
        System.out.println("请输入数字:");
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        switch (test)
        {
            case 1:
                System.out.println("001");
                break;
            case 2:
                System.out.println("002");
                break;
            default:
                System.out.println("003");
                break;
        }
    }
}
