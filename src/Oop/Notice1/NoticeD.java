package Oop.Notice1;

public class NoticeD
{
    int age;//成员变量
    public void method(int age)//这里的age是局部变量
    {
        System.out.println(this.age);//加this表示成员变量
        //不加this就是就近原则，定义了两个age，就用最近的局部变量
        this.age = age;
        System.out.println(this.age);
    }
}
