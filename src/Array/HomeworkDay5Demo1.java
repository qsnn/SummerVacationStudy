package Array;

import java.util.Scanner;

public class HomeworkDay5Demo1
{
    public static void main(String[] args)
    {
        int[] arr = {12,14,31,58,65,66,70,77,88,91};
        System.out.println("请输入一个数字");
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        int len = 11;
        int[] arr2 = new int[11];
        int index = 10;
        for(int i = 0; i < 10; i++)
        {
            if(input == arr[i])
            {
                len = 10;
                break;
            }
        }
        if(len == 10)
        {
            arr2 = arr;
        }
        else if(len == 11)
        {
            for(int i = 0; i < 10; i++)
            {
              if(arr[i] > input)
                {
                   index = i;
                   break;
                }
            }
            arr2[index] = input;
            for(int i = 0; i < 10; i++)
            {
                if(arr[i] < input)
                {
                    arr2[i] = arr[i];
                }
                else if (arr[i] > input)
                {
                    arr2[i + 1] = arr[i];
                }
            }
        }
        else
        {
            System.out.println("ERROR");
        }
        for(int i = 0; i < len; i++)
        {
            System.out.println(arr2[i]);
        }
    }
}
