import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class CharStack {
    private char[] array;
    private int top;
    private int size;

    public CharStack(int size) {
        this.size = size;
        array = new char[size];
        top = -1;
    }

    public void push(char c) {
        array[++top] = c;
    }

    public char pop() {
        return array[top--];
    }

    public char peek() {
        return array[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}

public class InfixToPostfixConverter {
    private static CharStack operators = new CharStack(100);

    public static void main(String[] argv) throws IOException {
        String infix;

        // create an input stream object
        BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

        // get input from the user
        System.out.print("\nEnter the infix expression you want to convert: ");
        infix = keyboard.readLine();

        // output as postfix
        System.out.println("Postfix expression for the given infix expression is: " + toPostfix(infix));
    }

    private static String toPostfix(String infix) {
        char symbol;
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < infix.length(); ++i) {
            symbol = infix.charAt(i);

            if (Character.isLetter(symbol)) {
                postfix.append(symbol);
            } else if (symbol == '(') {
                operators.push(symbol);
            } else if (symbol == ')') {
                while (operators.peek() != '(') {
                    postfix.append(operators.pop());
                }
                operators.pop(); // remove '('
            } else {
                while (!operators.isEmpty() && operators.peek() != '(' && prec(symbol) <= prec(operators.peek())) {
                    postfix.append(operators.pop());
                }
                operators.push(symbol);
            }
        }

        while (!operators.isEmpty()) {
            postfix.append(operators.pop());
        }

        return postfix.toString();
    }

    private static int prec(char x) {
        if (x == '+' || x == '-') {
            return 1;
        } else if (x == '*' || x == '/' || x == '%') {
            return 2;
        } else {
            return 0;
        }
    }
}
