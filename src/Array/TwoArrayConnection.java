package Array;

import java.util.Arrays;

public class TwoArrayConnection
{
    public static void main(String[] args)
    {
        int[] arr1 = {1,2};
        int[] arr2 = arr1;
        //那么两个arr就会绑在一起，随便改变一个，另外一个都会变
        arr1[1] = 3;
        System.out.println(arr2[1]);
    }

}
