package Week1;

public class Twelve {
    private double width;
    private double height;

    public Twelve(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle: width = " + width + ", height = " + height;
    }

    public static void main(String[] args) {
        Twelve rectangle = new Twelve(5.0, 3.0);
        System.out.println(rectangle);
    }
}