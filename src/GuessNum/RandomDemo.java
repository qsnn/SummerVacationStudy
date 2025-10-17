package GuessNum;

import java.util.Random;

public class RandomDemo
{
    public static void main(String[] args)
    {
        java.util.Random r = new java.util.Random();
        int n = r.nextInt(100);
        System.out.println(n);
    }
}
