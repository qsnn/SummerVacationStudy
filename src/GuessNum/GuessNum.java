package GuessNum;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class GuessNum
{
    public static void main(String[] args)
    {
        Random rand = new Random();
        int guess = rand.nextInt(101);
        System.out.println("系统已生成随机数（0-100），\n请用户猜一猜：");
        while(true)
        {
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            if(guess == num)
            {
                System.out.println("恭喜你答对了！");
                break;
            }
            else if(guess > num)
            {
                System.out.println("是你格局小了\n再来！" );
            }
            else
            {
                System.out.println("太大了！\n再来！" );
            }
        }

    }

}
