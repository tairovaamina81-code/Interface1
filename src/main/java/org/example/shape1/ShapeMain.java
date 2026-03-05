package org.example.shape1;

public class ShapeMain {
    public static void main(String[] args) {
        Rectangle area = new Rectangle(23, 34);
        //area.getArea();
        System.out.println("the Area is: "+ area.getArea());

        Circle circle = new Circle(12);
        System.out.println("Circle equal to: "+ circle.getArea());
    }
}
