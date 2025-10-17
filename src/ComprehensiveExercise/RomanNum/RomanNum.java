package ComprehensiveExercise.RomanNum;

import java.util.Scanner;
import java.util.StringJoiner;

public class RomanNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String romanNum = sc.nextLine();
        System.out.println(toRomanNum(romanNum));
    }
    public static String toRomanNum(String romanNum) {
        String[] arr = {"","I","II","III","IV","V","VI","VII","VIII","IX"};
        StringJoiner sj = new StringJoiner(",");
        if (romanNum.isEmpty()) {
            return "";
        }
        else{
            for (int i = 0; i < romanNum.length(); i++) {
                sj.add(arr[romanNum.charAt(i) - '0']);
            }
        }
        return sj.toString();
    }
}
