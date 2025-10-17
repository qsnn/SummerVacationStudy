package Utils;

public class ArrayUtil {
    private ArrayUtil() {}
    public static void printArray(int[] arr) {
        System.out.println("[");
        for (int i = 0; i < arr.length; i++) {
            if(i < arr.length-1)
                System.out.print(arr[i] + ",");
            if(i == arr.length-1)
                System.out.print(arr[i]);
        }
        System.out.println("[");
    }
    public static void printArray(double[] arr) {
        System.out.println("[");
        for (int i = 0; i < arr.length; i++) {
            if(i < arr.length-1)
                System.out.print(arr[i] + ",");
            if(i == arr.length-1)
                System.out.print(arr[i]);
        }
        System.out.println("[");
    }
    public static void getAverage(int[] arr) {
        int sum = 0;
        for (int j : arr) {
            sum += j;
        }
        double avg = (double) sum / arr.length;
    }
}
