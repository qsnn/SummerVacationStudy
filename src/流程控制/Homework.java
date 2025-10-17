package 流程控制;

import java.util.Arrays;
import java.util.Scanner;

//2019年1月1日起，国家推出新的个人所得税政策，起征点上调值5000元。也就是说
// 税前工资扣除三险一金（三险一金数额假设是税前工资的10%）后如果不足5000元，则不交税。
//​	0 ~ 5000元的部分不交税
//​	5000 ~ 12000元的部分，交税10%
//​	12000 ~ 25000的部分 ， 交税20%
//​	25000 ~ 35000的部分，交税25%
//​	35000 ~ 55000的部分，交税30%
//​	55000 ~ 80000的部分，交税35%
//​	超过80000的部分，交税45%
//比如：黑马某学员入职一家企业后，税前工资是15000，
// 则他每月该交个税的部分是15000-1500-5000=8500元，个税缴纳数额是3000×3%+5500×10%=640元。税后工资12860元。
//
//请完成一个个税计算程序，在用户输入税前工资后，计算出他对应的纳税数额，以及税后工资为多少？
public class Homework
{
    public static void main(String[] args)
    {
        System.out.println("输入你的工资： " );
        Scanner sc = new Scanner(System.in);
        double money = sc.nextDouble();
        //除了下面这个还可以用tax来求
        double money1 = money * 0.9 , moneyend = 0;
        double edu;
        if(money1 > 80000)
        {
            moneyend += (money1 - 80000)*0.55;
        }
        if(money1 > 55000)
        {
            edu = money1 < 80000 ? money1 : 80000;
            moneyend += (edu - 55000)*0.65;
        }
        if(money1 > 35000)
        {
            edu = money1 < 55000 ? money1 : 55000;
            moneyend += (edu - 35000)*0.7;
        }
        if(money1 > 25000)
        {
            edu = money1 < 35000 ? money1 : 35000;
            moneyend += (edu - 25000)*0.75;
        }
        if(money1 > 12000)
        {
            edu = money1 < 25000 ? money1 : 25000;
            moneyend += (edu - 12000)*0.8;
        }
        if(money1 > 5000)
        {
            edu = money1 < 12000 ? money1 : 12000;
            moneyend += (edu - 5000)*0.9;
            moneyend += 5000;
        }
        if(money1 <= 5000)
        {
            moneyend = money1;
        }
        System.out.println("您的最终工资是" + moneyend);
    }
}
