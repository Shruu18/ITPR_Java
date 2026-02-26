class AverageThread extends Thread {
    int[] numbers;

    AverageThread(int[] numbers) {
        this.numbers = numbers;
    }

    @Override
    public void run() {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double average = sum / (double) numbers.length;
        System.out.println("Average of first 10 numbers: " + average);
    }
}

class SquareThread extends Thread {
    int[] arr;

    SquareThread(int[] arr) {
        this.arr = arr;
    }

    @Override
    public void run() {
        System.out.println("Squares of array elements:");
        for (int num : arr) {
            System.out.println(num + "^2 = " + (num * num));
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        // Numbers for average calculation
        int[] first10 = {1,2,3,4,5,6,7,8,9,10};
        // Array for square calculation
        int[] arr = {1, 20, 50, 15, 30};

        // Create threads
        Thread t1 = new AverageThread(first10);
        Thread t2 = new SquareThread(arr);

        // Start first thread
        t1.start();

        try {
            // Wait for t1 to finish before starting t2
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Start second thread
        t2.start();
    }
}