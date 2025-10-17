package Oop.Constructor;

public class Student
{
    private String name;
    private int age;
    //下面是构造方法(相当于结构体进一步分解)
    // 注意：构造方法没有返回值
    //      构造方法不能手动调用，虚拟机自动调用
    //      调用的时候根据参数个数选择构造方法
    //      系统会自动生成无参构造
    //      但当我们定义了有参的,就不会生成无参的
    //1、空参对象
    public Student()
    {
        System.out.println("看看我运行了吗");
    }
    //2、带全部参数的构造方法：可创建时直接赋值
    public Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
    public int getAge()
    {
        return age;
    }
}
