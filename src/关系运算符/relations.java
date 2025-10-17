package 关系运算符;

public class relations
{
    public static void main(String[] args)
    {
        int a = 10;
        System.out.println(a <= 20 & a > 5);
        // 下面的^是一真一假时true，两真或两假时取false
        // 其他和C语言类似：&&---->& ， ||---->| , !
        System.out.println(true^false);
        // 但是！&&和||在java里面是短路运算符
        // 就是如果第一个不符合，那就省略后续运算
        // 这样加快运行速度，且运行结果一样，更常用
    }
}