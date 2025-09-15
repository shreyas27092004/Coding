class IntStack {
    private int size;
    private int[] items;
    private int top;

    public IntStack(int size) {
        this.size = size;
        items = new int[size];
        top = -1;
    }

    public void push(int ele) {
        if (top == (size - 1)) {
            System.out.println("Stack Overflow");
        } else {
            items[++top] = ele;
        }
    }

    public int pop() {
        if (top == -1) {
            System.out.println("No Elements");
            return -1;
        } else {
            return items[top--];
        }
    }

    public int peek() {
        if (top == -1) {
            System.out.println("No Elements");
            return -1;
        } else {
            return items[top];
        }
    }

    public void display() {
        System.out.println();
        if (top == -1) {
            System.out.println("No Elements");
        } else {
            System.out.println("Stack is");
            for (int i = 0; i <= top; i++) {
                System.out.println(items[i]);
            }
        }
    }
}

public class PostfixEvaluatorExample
{
    private IntStack stack;
    private String postfix;

    public PostfixEvaluatorExample(String str) 
	{
        postfix = str;
        stack = new IntStack(100);
    	}

    public boolean isOperand(char ch) 
	{
        return ch >= '0' && ch <= '9';
    	}

    public int evaluate() 
	{
        char[] po = postfix.toCharArray();
        int i = 0, a, b;

        while (i < po.length) 
	{
            if (isOperand(po[i])) 
		{
                stack.push(po[i] - '0');
            	}
	    else 
		{
                a = stack.pop();
                b = stack.pop();
                switch (po[i]) 
		    {
                    case '+':
                        stack.push(a + b);
                        break;
                    case '-':
                        stack.push(b - a);
                        break;
                    case '*':
                        stack.push(a * b);
                        break;
                    case '/':
                        stack.push(b / a);
                        break;
                    case '%':
                        stack.push(b % a);
                        break;
                    }
            }
            i++;
        }
        return stack.pop();
    }
}
