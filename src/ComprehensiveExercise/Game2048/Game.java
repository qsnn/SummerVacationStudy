package ComprehensiveExercise.Game2048;

import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

import static ComprehensiveExercise.Game2048.Desktop.load_in_overdesktop;
import static ComprehensiveExercise.Game2048.Game2048Main.LEN;
import static ComprehensiveExercise.Game2048.Game2048Main.desktop;

public class Game {
    public static void menu() {
        while (true) {
            System.out.print("版权所有：qsnn\n版本：0.0.1\n");
            System.out.print(" ________________________ \n");
            System.out.print("||----------------------||\n");
            System.out.print("||         2048         ||\n");
            System.out.print("||______________________||\n");
            System.out.print(" ------------------------ \n");
            System.out.print("\n请输入数字来确定游戏是否要开始:\n");
            System.out.print("数字1 *> 开始\n");
            System.out.print("数字2 *> 结束\n");
            System.out.print("数字3 *> 查看更新日志\n");
            System.out.print(" *>");
            String choose1;
            Scanner scan = new Scanner(System.in);
            choose1 = scan.nextLine();
            if (Objects.equals(choose1, "1")) {
                game();
            } else if (Objects.equals(choose1, "2")) {
                System.out.print("\n真遗憾,后面很好玩呢\n");
                String sc = scan.nextLine();
                break;
            } else if (Objects.equals(choose1, "3")) {
                version();
            } else {
                System.out.print("请输入正确的数字\n1秒后重来！");
                try {
                    // 使当前线程暂停执行1000毫秒（1秒）
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    // 处理线程被中断的情况
                    e.printStackTrace();
                }
            }
        }
    }


    public static void game() {
        Desktop.create_desktop();
        Desktop.print_desktop();
        while (true) {
            type_in();
            Desktop.print_desktop();
            try {
                // 使当前线程暂停执行1000毫秒（1秒）
                Thread.sleep(200);
            } catch (InterruptedException e) {
                // 处理线程被中断的情况
                e.printStackTrace();
            }
            int result = check();
            if (result == 666)//胜利
            {
                System.out.print("\033[32m恭喜您胜利路！\n");
                Desktop.print_desktop();
                System.out.print("\033[0m");
                Scanner sc = new Scanner(System.in);
                String s = sc.nextLine();
                break;
            } else if (result == 1)//失败
            {
                System.out.print("\033[31m真遗憾，您失败了。\n");
                Desktop.print_desktop();
                System.out.print("\033[0m");
                Scanner sc = new Scanner(System.in);
                String c = sc.nextLine();
                break;
            }
        }
    }


    public static void type_in() {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        while (true)
        {
            if (Objects.equals(s, "d"))
            {
                // 右箭头键被按下
                for (int i = 0; i < LEN; i++)//总共四行
                {
                    //平移
                    for (int time = 0; time < 3; time++)//循环3次
                    {
                        for (int j = LEN - 1; j > 0; j--)//从最右边开始，每个格子都包括到
                        {
                            if (desktop[i][j] == 0)
                            {
                                desktop[i][j] = desktop[i][j - 1];
                                desktop[i][j - 1] = 0;
                            }
                        }
                    }
                    //合并数字
                    for (int j = LEN - 1; j > 0; j--)//从最右边开始，每个格子都包括到
                    {
                        if (desktop[i][j] != 0 && desktop[i][j] == desktop[i][j - 1])
                        {
                            desktop[i][j] *= 2;
                            desktop[i][j - 1] = 0;
                        }
                    }

                    //合并后平移
                    for (int time = 0; time < 2; time++)//循环两次
                    {
                        for (int j = LEN - 1; j > 0; j--)//从最右边开始，每个格子都包括到
                        {
                            if (desktop[i][j] == 0)
                            {
                                desktop[i][j] = desktop[i][j - 1];
                                desktop[i][j - 1] = 0;
                            }
                        }

                    }
                }
                break;
            }

            else if (Objects.equals(s, "a"))
            {
                // 左箭头键被按下
                for (int i = 0; i < LEN; i++)//总共四行
                {
                    //平移
                    for (int time = 0; time < 3; time++)//循环3次
                    {
                        for (int j = 0; j < LEN - 1; j++)//从最左边开始，每个格子都包括到
                        {
                            if (desktop[i][j] == 0)
                            {
                                desktop[i][j] = desktop[i][j + 1];
                                desktop[i][j + 1] = 0;
                            }
                        }
                    }
                    //合并数字
                    for (int j = 0; j < LEN - 1; j++)//从最左边开始，每个格子都包括到
                    {
                        if (desktop[i][j] != 0 && desktop[i][j] == desktop[i][j + 1])
                        {
                            desktop[i][j] *= 2;
                            desktop[i][j + 1] = 0;
                        }
                    }

                    //合并后平移
                    for (int time = 0; time < 2; time++)//循环两次
                    {
                        for (int j = 0; j < LEN - 1; j++)//从最左边开始，每个格子都包括到
                        {
                            if (desktop[i][j] == 0)
                            {
                                desktop[i][j] = desktop[i][j + 1];
                                desktop[i][j + 1] = 0;
                            }
                        }
                    }
                }
                break;
            }

            else if (Objects.equals(s, "w"))
            {
                // 上箭头键被按下
                for (int i = 0; i < LEN; i++)//总共四行
                {
                    //平移
                    for (int time = 0; time < 3; time++)//循环3次
                    {
                        for (int j = 0; j < LEN - 1; j++)//从最上边开始，每个格子都包括到
                        {
                            if (desktop[j][i] == 0)
                            {
                                desktop[j][i] = desktop[j + 1][i];
                                desktop[j + 1][i] = 0;
                            }
                        }
                    }
                    //合并数字
                    for (int j = 0; j < LEN - 1; j++)//从最上边开始，每个格子都包括到
                    {
                        if (desktop[j][i] != 0 && desktop[j][i] == desktop[j + 1][i])
                        {
                            desktop[j][i] *= 2;
                            desktop[j + 1][i] = 0;
                        }
                    }

                    //合并后平移
                    for (int time = 0; time < 2; time++)//循环两次
                    {
                        for (int j = 0; j < LEN - 1; j++)//从最上边开始，每个格子都包括到
                        {
                            if (desktop[j][i] == 0)
                            {
                                desktop[j][i] = desktop[j + 1][i];
                                desktop[j + 1][i] = 0;
                            }
                        }
                    }

                }
                break;
            }

            else if (Objects.equals(s, "s"))
            {
                // 下箭头键被按下
                for (int i = 0; i < LEN; i++)//总共四行
                {
                    //平移
                    for (int time = 0; time < 3; time++)//循环3次
                    {
                        for (int j = LEN - 1; j > 0; j--)//从最下边开始，每个格子都包括到
                        {
                            if (desktop[j][i] == 0)
                            {
                                desktop[j][i] = desktop[j - 1][i];
                                desktop[j - 1][i] = 0;
                            }
                        }
                    }
                    //合并数字
                    for (int j = LEN - 1; j > 0; j--)//从最下边开始，每个格子都包括到
                    {
                        if (desktop[j][i] != 0 && desktop[j][i] == desktop[j - 1][i])
                        {
                            desktop[j][i] *= 2;
                            desktop[j - 1][i] = 0;
                        }
                    }
                    //合并后平移
                    for (int time = 0; time < 2; time++)//循环两次
                    {
                        for (int j = LEN - 1; j > 0; j--)//从最下边开始，每个格子都包括到
                        {
                            if (desktop[j][i] == 0)
                            {
                                desktop[j][i] = desktop[j - 1][i];
                                desktop[j - 1][i] = 0;
                            }
                        }
                    }
                }
                break;
            }
        }
        create_2();
        load_in_overdesktop();

    }


    public static void create_2() {
        while (true) {
            Random r = new Random();
            int x = r.nextInt(4);
            int y = r.nextInt(4);
            if (desktop[x][y] == 0) {
                desktop[x][y] = 2;
                break;
            }
        }
        load_in_overdesktop();
    }


    public static int check() {
        for (int i = 0; i < LEN; i++) {
            for (int j = 0; j < LEN; j++) {
                if (desktop[i][j] == 2048) {
                    return 666;
                }
            }
        }
        for (int i = 0; i < LEN; i++) {
            for (int j = 0; j < LEN; j++) {
                if (desktop[i][j] == 0) {
                    return 0;
                }
            }
        }
        return 1;
    }


    public static void version() {
        System.out.print("v0.0.1：2048小游戏上线。\n");
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
    }
}
