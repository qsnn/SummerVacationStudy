package ComprehensiveExercise.Game2048;

import java.util.Random;

import static ComprehensiveExercise.Game2048.Game2048Main.desktop;
import static ComprehensiveExercise.Game2048.Game2048Main.overdesktop;

public class Desktop {
    private static final int LEN = 4;

    public static void print_desktop() {
        System.out.print("这是2048小游戏\n");
        System.out.print("游戏玩法：按w键回车往上移，以此类推。\n");
        System.out.print("         当你得到数字2048即胜利。\n");
        System.out.print("         当格子被填满而没达到2048即失败。\n");
        System.out.print("请开始你的表演！\n");
        System.out.print(" ___________________________ \n");
        System.out.print("|      |      |      |      |\n");
        System.out.printf("|%4s  |%4s  |%4s  |%4s  |\n", overdesktop[0][0], overdesktop[0][1], overdesktop[0][2], overdesktop[0][3]);
        System.out.print("|---------------------------\n");
        System.out.print("|      |      |      |      |\n");
        System.out.printf("|%4s  |%4s  |%4s  |%4s  |\n", overdesktop[1][0], overdesktop[1][1], overdesktop[1][2], overdesktop[1][3]);
        System.out.print("|---------------------------\n");
        System.out.print("|      |      |      |      |\n");
        System.out.printf("|%4s  |%4s  |%4s  |%4s  |\n", overdesktop[2][0], overdesktop[2][1], overdesktop[2][2], overdesktop[2][3]);
        System.out.print("|---------------------------\n");
        System.out.print("|      |      |      |      |\n");
        System.out.printf("|%4s  |%4s  |%4s  |%4s  |\n", overdesktop[3][0], overdesktop[3][1], overdesktop[3][2], overdesktop[3][3]);
        System.out.print("|___________________________\n");
    }
    public static void create_desktop(){
        for (int i = 0; i < LEN; i++) {
            for (int j = 0; j < LEN; j++) {
                desktop[i][j] = 0;
            }
        }
        Random r = new Random();
        int count = 0;
        while (true) {
            int x = r.nextInt(LEN) % 4;
            int y = r.nextInt(LEN) % 4;
            if (desktop[x][y] == 2) {
                continue;
            }
            desktop[x][y] = 2;
            count++;
            if (count == 2) {
                break;
            }
        }
        load_in_overdesktop();
    }
    public static void load_in_overdesktop() {
        for (int i = 0; i < LEN; i++) {
            for (int j = 0; j < LEN; j++) {
                if (desktop[i][j] == 0) {
                    overdesktop[i][j] = " ";
                } else {
                    overdesktop[i][j] = String.format("%d", desktop[i][j]);
                }
            }
        }
    }
}
