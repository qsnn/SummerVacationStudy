package Oop.Private;

public class Girlfriend
{
    //private表示只能在本类里面用
    private int age;
    private String name;
    public void setAge(int a)
    {
        if(a >= 18 && a <= 50)
        {
            age = a;
        }
        else
        {
            System.out.println("非法数据");
        }
    }

    public int getAge()
    {
        return age;
    }
    public void setName(String n)
    {
        name = n;
    }
    public String getName()
    {
        return name;
    }
}
