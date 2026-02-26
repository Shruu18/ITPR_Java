import java.util.Scanner;

class Car {
    String make;
    String model;
    short year;
    int price;

    Car(String make, String model, short year, int price) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    void display() {
        System.out.println("Car Details:");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Price: " + price);
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cars to create: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        Car[] cars = new Car[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for Car " + (i + 1) + ":");

            System.out.print("Make: ");
            String make = sc.nextLine();

            System.out.print("Model: ");
            String model = sc.nextLine();

            System.out.print("Year: ");
            short year = sc.nextShort();

            System.out.print("Price: ");
            int price = sc.nextInt();
            sc.nextLine(); 

            cars[i] = new Car(make, model, year, price);
            System.out.println();
        }

        System.out.println("Displaying all car details:");
        for (Car car : cars) {
            car.display();
        }

        sc.close();
    }
}
