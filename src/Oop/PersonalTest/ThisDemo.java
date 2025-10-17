package Oop.PersonalTest;

import java.util.Arrays;

public class ThisDemo
{
    public static void main(String[] args)
    {
        GirlFriend gf = new GirlFriend();
        gf.setName("abc");
        System.out.println(gf.getName());
    }
}
class GirlFriend
{
    private String name;
    private int age;
    private String gender;
    public void setName(String name)
    {
        //name = name;
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
}