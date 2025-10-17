package ComprehensiveExercise;

import java.util.Arrays;
import java.util.Scanner;

public class AirlineTickits
{
    public static void main(String[] args)
    {
        System.out.print("请输入机票原价：");
        Scanner sc1 = new Scanner(System.in);
        double price = sc1.nextDouble();
        System.out.print("请输入月份：");
        Scanner sc2 = new Scanner(System.in);
        double month = sc2.nextDouble();
        System.out.print("请输入座位（头等：1，经济：2）：" );
        Scanner sc3 = new Scanner(System.in);
        int choose = sc3.nextInt();
        double priceend = 999999999;
        if(month > 4 && month < 11)
        {
            if(choose == 1)
            {
                priceend = price * 0.9;
            }
            else if(choose == 2)
            {
                priceend = price * 0.85;
            }
            else
            {
                System.out.println("请选择正确的舱位 ");
            }
            System.out.println("您的最终票价为：" + priceend);
        }
        else if((month > 0 && month < 5)||(month > 10 && month < 13))
        {
            if(choose == 1)
            {
                priceend = price * 0.7;
            }
            else if (choose == 2)
            {
                priceend = price * 0.65;
            }
            else
            {
                System.out.println("请选择正确的舱位 ");
            }
            System.out.println("您的最终票价为：" + priceend);
        }
        else
        {
            System.out.println("您输入的月份有误");
        }
    }
}
