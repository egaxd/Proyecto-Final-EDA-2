package AVL;

public class Node {
    int value;
    Node left;
    Node right;
    int height = 0;

    public Node(int value) {
        this.value = value;
    }
}