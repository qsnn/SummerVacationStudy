package Oop.PersonalTest;

import java.util.Arrays;

public class Together
{
    public static void main(String[] args)
    {
        Student s1 = new Student();
        s1.age = 10;
        s1.name = "Together";
        System.out.println(s1.age);
        System.out.println(s1.name);
    }
}
class Student
{
    int age;
    String name;
}
