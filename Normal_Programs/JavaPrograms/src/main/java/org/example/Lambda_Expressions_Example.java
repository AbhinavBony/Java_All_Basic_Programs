package org.example;
/*
interface Drawable{
public void draw();
}
interface Drawable{
    public void draw();
}
interface Hello{
    public String hey();
}
 */

interface Rectangle{
    public int area(int length, int breadth);

}
public class Lambda_Expressions_Example {
    public static void main(String[] args) {
        Rectangle rectangle = (length, breadth)-> {
            return  length * breadth;
        };
        //rectangle.area(7, 5);
        System.out.println("Area Of Rectangle: "+ rectangle.area(7, 5));
        /*
        int width = 10;
        //without using Lambda Expression.
//Drawable drawable = new Drawable() {
//    @Override
//    public void draw() {
//        System.out.println("Drawing with width: "+ 10);
//    }
//};
//drawable.draw();

        // with using lambda expressions.
        Drawable drawable = ()-> {
            System.out.println("Drawing with width: "+ width);
        };
        drawable.draw();

        Hello hello = ()-> {
            return "hello from java world";
        };
        System.out.println(hello.hey());
         */

    }
}
