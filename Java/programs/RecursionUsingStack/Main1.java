import java.util.Stack;

public class Main1 {

    static Stack<Integer> st = new Stack<>();

    static void insertAtBottom(int x) {
        if (st.isEmpty())
            st.push(x);
        else {
            int a = st.pop();
            insertAtBottom(x);
            st.push(a);
        }
    }

    static void reverse() {
        if (st.size() > 0) {
            int x = st.pop();
            reverse();
            insertAtBottom(x);
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            st.push(i);
        }

        System.out.println("Original Stack");
        System.out.println(st);

        reverse();

        System.out.println("Reversed Stack");
        System.out.println(st);
    }
}
