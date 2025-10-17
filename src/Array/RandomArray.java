package Array;

import java.util.Random;

public class RandomArray
{
    public static void main(String[] args)
    {
        int[] arr = new int[]{1,2,3,4,5,6,7,8,9,10};
        for(int i = 0; i < arr.length; i++)
        {
            int temp = arr[i];
            Random r =  new Random();
            int index = r.nextInt(arr.length);
            arr[i] = arr[index];
            arr[index] = temp;
        }
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + "\n");
        }
    }
}
