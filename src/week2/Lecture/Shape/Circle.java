package week2.Lecture.Shape;

import java.util.Scanner;

public class Circle extends Shape {

    private double radius;
    public Circle (String name) {
        super (name);
        radius = 0;
    }

    /**
     * Return the area of the shape
     *
     * @return
     */
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    /**
     * Return the perimeter of the shape
     *
     * @return
     */
    @Override
    public double getPerimeter() {
        return Math.PI * 2 * radius;
    }

    /**
     * Return input based on the shape type
     *
     * @return
     */
    @Override
    public void getInput() {
        Scanner in = new Scanner(System.in);
        boolean correctInput = false;
        while (!correctInput) {
            System.out.println("Enter radius: ");
            try {
                radius = Double.parseDouble(in.nextLine());
                if (radius < 0) {
                    throw new NumberFormatException();
                }
                correctInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input");
            }
        }
    }
}
