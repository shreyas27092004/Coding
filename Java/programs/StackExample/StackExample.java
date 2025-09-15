import java.util.Scanner;

public class StackExample {
    static final int MAX = 100;
    int top = -1;
    int[] stack = new int[MAX];

    public static void main(String args[]) {
        StackExample stackExample = new StackExample();
        int opt, val;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("1. PUSH");
            System.out.println("2. POP");
            System.out.println("3. PEEK");
            System.out.println("4. DISPLAY STACK");
            System.out.println("5. EXIT");
            System.out.println("\nEnter Your Option: ");
            opt = scanner.nextInt();

            switch (opt) {
                case 1:
                    System.out.println("Enter the value to be added to the stack: ");
                    val = scanner.nextInt();
                    stackExample.push(val);
                    break;

                case 2:
                    stackExample.pop();
                    break;

                case 3:
                    stackExample.peek();
                    break;

                case 4:
                    stackExample.display();
                    break;
            }
        } while (opt != 5);
    }

    public void push(int val) {
        if (top == MAX - 1) {
            System.out.println("Stack is FULL!");
        } else {
            top++;
            stack[top] = val;
            System.out.println("Element added to the stack is: " + val);
            display();
        }
    }

    public void pop() {
        if (top == -1) {
            System.out.println("Stack is EMPTY!");
        } else {
            int x = stack[top];
            System.out.println("The element deleted from the stack is: " + x);
            top--;
            display();
        }
    }

    public void peek() {
        if (top == -1) {
            System.out.println("Stack is EMPTY!");
        } else {
            int n = stack[top];
            System.out.println("The value at the top of the stack is: " + n);
        }
    }

    public void display() {
        if (top == -1) {
            System.out.println("STACK IS EMPTY!");
        } else {
            System.out.println("The elements in the stack are:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }
}
