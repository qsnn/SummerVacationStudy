package Array;

public class HomeworkDay5Demo2
{
    public static void main(String[] args)
    {
        int[] arr = {12,42,23,76,35,80,45,68,86,786,5,45,44};
        int ji = 0;
        int ou = 0;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]%2 == 1)
            {
                ji++;
            }
            else if(arr[i]%2 == 0)
            {
                ou++;
            }
        }
        //于是我们得到奇数和偶数的项数
        int[] brr = new int[arr.length];
        for(int i=0, j=0, o=ji; i<arr.length; i++)
        {
            if(arr[i]%2 == 1)
            {
                brr[j] = arr[i];
                j++;
            }
            else if(arr[i]%2 == 0)
            {
                brr[o] = arr[i];
                o++;
            }
        }
        for(int i = 0; i<brr.length; i++)
        {
            System.out.println(brr[i]);
        }


    }
}
