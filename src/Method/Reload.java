package Method;

import java.util.Arrays;

public class Reload
{
    public static void main(String[] args)
    {
        //这些方法名一样，参数数量不一样的可以进行方法重载
        //不管返回值是什么，只要看参数个数，参数个数不一样才可以构成
        System.out.println(sum(1,2,3));
        System.out.print(sum(1,2));
        //有ln就代表打印完换行
    }

    public static int sum(int a, int b)
    {
        return a+b;
    }
    public static int sum(int a, int b, int c)
    {
        return a+b+c;
    }

    public static double sum(int a, int b, int c, int d)
    {
        return a + b + c + d;
    }
}
