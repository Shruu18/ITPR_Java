class Rectangle {
    int length;
    int width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    int area() {
        return length * width;
    }
}

public class RectangleComparison {
    public static void main(String[] args) {
        
        Rectangle rect1 = new Rectangle((int)(Math.random() * 10 + 1), (int)(Math.random() * 10 + 1));
        Rectangle rect2 = new Rectangle((int)(Math.random() * 10 + 1), (int)(Math.random() * 10 + 1));

        System.out.println("Rectangle1: length = " + rect1.length + ", width = " + rect1.width + ", area = " + rect1.area());
        System.out.println("Rectangle2: length = " + rect2.length + ", width = " + rect2.width + ", area = " + rect2.area());

        if (rect1.area() > rect2.area()) {
            System.out.println("Rectangle1 > Rectangle2");
        } else if (rect1.area() < rect2.area()) {
            System.out.println("Rectangle1 < Rectangle2");
        } else {
            System.out.println("They are equal");
        }
    }
}