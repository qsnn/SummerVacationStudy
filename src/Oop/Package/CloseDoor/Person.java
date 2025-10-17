package Oop.Package.CloseDoor;

public class Person
{
    //相当于人调用了开关门的方法
    public static void main(String[] args)
    {
        Door d1 = new Door();
        d1.open();
    }
}
