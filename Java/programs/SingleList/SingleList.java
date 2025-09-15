import java.util.Scanner;

class Node {
    int info;
    Node next;
}

public class SingleList {
    private Node start, temp, p;

    SingleList() {
        start = null;
    }

    void insertBegin() {
        int value;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value to be inserted: ");
        temp = new Node();
        temp.info = scanner.nextInt();

        if (start == null) {
            start = temp;
            start.next = null;
        } else {
            temp.next = start;
            start = temp;
        }
    }

    void deleteEnd() {
        if (start == null) {
            System.out.println("List is empty");
        } else {
            p = start;
            while (p.next != null) {
                temp = p;
                p = p.next;
            }
            temp.next = null;
        }
    }

    void display() {
        if (start == null) {
            System.out.println("The List is Empty");
        } else {
            temp = start;
            System.out.println("Elements of the list are: ");
            while (temp != null) {
                System.out.print(temp.info + "->");
                temp = temp.next;
            }
            System.out.println("NULL");
        }
    }

    public static void main(String args[]) {
        int choice;
        SingleList m = new SingleList();
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("---------------------------------");
            System.out.println("Operations on singly linked list");
            System.out.println("---------------------------------");
            System.out.println("1. Insert Node at the beginning");
            System.out.println("2. Delete Node at last");
            System.out.println("3. Display Linked List");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Inserting Node at Beginning: ");
                    m.insertBegin();
                    break;

                case 2:
                    System.out.println("Delete a node at last: ");
                    m.deleteEnd();
                    break;

                case 3:
                    System.out.println("Display the list: ");
                    m.display();
                    break;
            }
        } while (choice != 4);
    }
}
