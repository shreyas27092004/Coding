import java.util.*;

public class Queue {
    int SIZE = 5;
    int items[] = new int[SIZE];
    int front, rear;

    Queue() {
        front = -1;
        rear = -1;
    }

    void enQueue(int element) {
        if (front == 0 && rear == SIZE - 1) {
            System.out.println("Queue is full");
        } else {
            if (front == -1) {
                front = 0;
            }
            rear++;
            items[rear] = element;
            System.out.println(element + " enqueued to the queue");
        }
    }

    int deQueue() {
        if (front == -1) {
            System.out.println("Queue is empty");
            return -1;
        } else {
            int element = items[front];
            if (front == rear) {
                front = -1;
                rear = -1;
            } else {
                front++;
            }
            System.out.println(element + " dequeued from the queue");
            return element;
        }
    }

    void display() {
        if (front == -1) {
            System.out.println("Empty Queue");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(items[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        int opt, val;
        Scanner s = new Scanner(System.in);

        do {
            System.out.println("1. ENQUEUE");
            System.out.println("2. DEQUEUE ");
            System.out.println("3. DISPLAY ");
            System.out.println("4. EXIT ");
            System.out.println("\nEnter Your Option: ");
            opt = s.nextInt();

            switch (opt) {
                case 1:
                    System.out.println("Enter the value to be added to the Queue: ");
                    val = s.nextInt();
                    q.enQueue(val);
                    break;

                case 2:
                    q.deQueue();
                    break;

                case 3:
                    q.display();
                    break;

                default:
                    if (opt != 4) {
                        System.out.println("Invalid option. Please enter a valid option.");
                    }
                    break;
            }
        } while (opt != 4);
    }
}
