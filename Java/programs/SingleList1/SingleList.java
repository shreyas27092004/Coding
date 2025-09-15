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

    void insertLast() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value to be inserted: ");
        temp = new Node();
        temp.info = scanner.nextInt();
        temp.next = null;

        if (start == null) {
            start = temp;
        } else {
            p = start;
            while (p.next != null) {
                p = p.next;
            }
            p.next = temp;
        }
    }

    void insertPos() {
        int pos;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the position at which node to be inserted: ");
        pos = scanner.nextInt();

        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        System.out.println("Enter the value to be inserted: ");
        temp = new Node();
        temp.info = scanner.nextInt();

        if (pos == 1) {
            temp.next = start;
            start = temp;
        } else {
            p = start;
            for (int i = 1; i < pos - 1 && p != null; i++) {
                p = p.next;
            }
            if (p == null) {
                System.out.println("Invalid position");
                return;
            }
            temp.next = p.next;
            p.next = temp;
        }
    }

    void deleteBegin() {
        if (start == null) {
            System.out.println("List is empty");
        } else {
            start = start.next;
        }
    }

    void deletePos() {
        int pos;
        Scanner scanner = new Scanner(System.in);

        if (start == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Enter the position of the value to be deleted: ");
        pos = scanner.nextInt();

        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            start = start.next;
        } else {
            p = start;
            for (int i = 1; i < pos - 1 && p != null; i++) {
                p = p.next;
            }
            if (p == null || p.next == null) {
                System.out.println("Invalid position");
                return;
            }
            p.next = p.next.next;
        }
    }

    void display() {
        if (start == null) {
            System.out.println("The List is Empty");
        } else {
            temp = start;
            System.out.println("Elements of list are: ");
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
            System.out.println("1. Insert node at last");
            System.out.println("2. Insert node at position");
            System.out.println("3. Delete Node at beginning");
            System.out.println("4. Delete a Particular Node");
            System.out.println("5. Display Linked List");
            System.out.println("6. Exit");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Inserting Node at Last: ");
                    m.insertLast();
                    break;
                case 2:
                    System.out.println("Inserting Node at a given position:");
                    m.insertPos();
                    break;
                case 3:
                    System.out.println("Delete a node at beginning: ");
                    m.deleteBegin();
                    break;
                case 4:
                    System.out.println("Delete a particular node: ");
                    m.deletePos();
                    break;
                case 5:
                    System.out.println("Display the list: ");
                    m.display();
                    break;
            }
        } while (choice != 6);
    }
}
