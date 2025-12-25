import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Queue queue = new Queue();
        System.out.println("Enter the number of elements to be pushed into queue: ");
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            System.out.println("Enter the element that should be pushed into the queue: ");
            queue.enqueue(sc.nextInt());
        }
        queue.display();
        while (!queue.isEmpty()) {
            queue.dequeue();
        }
    }
}