package week2.Lecture.Shape;

import week2.Lecture.Shape.Shape;

public class ShapeTest {
    public static void main(String[] args) {

        Shape shape = new Circle("Circle");
        shape.getInput();

        System.out.println(shape.getArea());
        System.out.println(shape.getPerimeter());
    }
}
