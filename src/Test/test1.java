package Test;

import java.util.Random;

public class test1 {
    public static void main(String[] args) {
        Random rand = new Random();
        int randomNum = rand.nextInt(100) + 1;
        System.out.println(randomNum);
    }
}
