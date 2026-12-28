// A node stores one page address and a link to the next node in the stack.
public class Node {
    String data;
    Node next;

    // Create a node whose next reference is initially empty.
    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}
