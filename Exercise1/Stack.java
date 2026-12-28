// A linked-list implementation of a String stack (Last In, First Out).
public class Stack {
    // The top reference always points to the most recently pushed node.
    private Node top;

    // Insert a new node at the head; this operation takes O(1) time.
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // Remove and return the top value. An empty stack returns null.
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String value = top.data;
        top = top.next;
        return value;
    }

    // Read the top value without removing its node.
    public String peek() {
        return isEmpty() ? null : top.data;
    }

    // A stack is empty when it has no top node.
    public boolean isEmpty() {
        return top == null;
    }

    // Print values from the top of the stack down to the bottom.
    public void display() {
        if (isEmpty()) {
            System.out.print("(empty)");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
    }
}
