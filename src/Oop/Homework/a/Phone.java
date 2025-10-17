package Oop.Homework.a;

public class Phone
{
    //## 题目1（完成）
    //
    //定义手机类，手机有品牌(brand),价格(price)和颜色(color)三个属性，有打电话call()和sendMessage()两个功能。
    //
    //请定义出手机类，类中要有空参、有参构造方法，set/get方法。
    //
    //定义测试类，在主方法中使用空参构造创建对象，使用set方法赋值。
    //
    //调用对象的两个功能，打印效果如下：
    //
    //```
    //正在使用价格为3998元黑色的小米手机打电话....
    //正在使用价格为3998元黑色的小米手机发短信....
    //```
    private String brand;
    private String color;
    private double price;
    public void call(double price, String brand, String color) {
        System.out.println("正在使用价格为" + price + "元" + color + "的" + brand + "手机打电话....");
    }

    public void message(double price, String brand, String color)
    {
        System.out.println("正在使用价格为" + price + "元" + color + "的" + brand + "手机发短信....");
    }
    public void setBrand(String brand){
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public Phone(){
    }

    public Phone(double price, String brand, String color){
        this.price = price;
        this.brand = brand;
        this.color = color;
    }

}
