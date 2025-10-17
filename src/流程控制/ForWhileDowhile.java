package 流程控制;

import java.util.Arrays;
import java.util.Scanner;

public class ForWhileDowhile
{
    //回文
    public static void main(String[] args)
    {
        int num;
        System.out.println("输入数字：");
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();
        int temp = num , yu , turn = 0;
        /*int wei = 0;
        int turn = 0;
        while(temp/10 > 0 || temp%10 > 0)
        {
            temp = temp/10;
            wei++;
        }
        System.out.println(wei);
        temp = num;
        for(int i = 0; i < wei; i++)
        {
            int temp1;
            temp1 = temp % 10;
            for(int j = 1; j < wei - i; j++)
            {
                temp1 = temp1 * 10;
            }
            turn += temp1 ;
            temp = temp / 10;
        }*/
        //System.out.println(turn);
        while(temp > 0)
        {
            yu = temp % 10;
            temp = temp / 10;
            turn = yu + turn*10;
        }
        System.out.println("args = " + turn);
        if(turn == num)
        {
            System.out.println("这是回文数");
        }
        else
        {
            System.out.println("不是回文数");
        }
    }
}
