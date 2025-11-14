import java.util.Scanner;

class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle rectangle = null;
        int choice;

        do {
            System.out.println("\n==== RECTANGLE PROGRAM ====");
            System.out.println("1. Create Rectangle");
            System.out.println("2. Show Area");
            System.out.println("3. Show Perimeter");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter length: ");
                    double length = sc.nextDouble();

                    System.out.print("Enter width: ");
                    double width = sc.nextDouble();

                    rectangle = new Rectangle(length, width);
                    System.out.println("Rectangle created successfully!");
                    break;

                case 2:
                    if (rectangle == null) {
                        System.out.println("Please create a rectangle first!");
                    } else {
                        System.out.printf("Area: %.2f%n", rectangle.calculateArea());
                    }
                    break;

                case 3:
                    if (rectangle == null) {
                        System.out.println("Please create a rectangle first!");
                    } else {
                        System.out.printf("Perimeter: %.2f%n", rectangle.calculatePerimeter());
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}