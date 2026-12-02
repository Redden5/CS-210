package week2.Lecture.Shape;

public abstract class Shape {

    private String name;

    public Shape (String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Return the area of the shape
     * @return
     */
    public abstract double getArea();

    /**
     * Return the perimeter of the shape
     * @return
     */
    public abstract double getPerimeter();

    /**
     * Return input based on the shape type
     * @return
     */
    public abstract void getInput();
}
