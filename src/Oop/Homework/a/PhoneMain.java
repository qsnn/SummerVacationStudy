package Oop.Homework.a;

public class PhoneMain
{
    public static void main(String[] args)
    {
        Phone p1 = new Phone();
        p1.setBrand("华为");
        p1.setColor("蓝色");
        p1.setPrice(6488);
        p1.call(p1.getPrice(), p1.getBrand(), p1.getColor());
    }
}
