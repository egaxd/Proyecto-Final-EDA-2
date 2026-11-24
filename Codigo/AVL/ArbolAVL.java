package AVL;

public class ArbolAVL {
    private Node root; 
    private int numOfNodes = 0;
    public ArbolAVL() {
        this.root = null;
    }

    public int size() {
        return numOfNodes;
    }

    private int height(Node node) {
        return node != null ? node.height : -1;
    }

    private void updateHeight(Node node) {
        int leftChildH = height(node.left);
        int rightChildH = height(node.right);
        node.height = Math.max(leftChildH, rightChildH)+1;
    }

    private int balanceFactor(Node node) {
        return height(node.right) - height(node.left);
    }

    private Node rightRotation(Node node) {
        Node leftChild = node.left;
        node.left = leftChild.right;
        leftChild.right = node;
        
        updateHeight(node);
        updateHeight(leftChild);

        return leftChild;
    }

    private Node leftRotation(Node node) {
        Node rightChild = node.right;
        node.right = rightChild.left;
        rightChild.left = node;

        updateHeight(node);
        updateHeight(rightChild);

        return rightChild;
    }

    private Node rebalance(Node node) {
        int bfactor = balanceFactor(node);
        //El subarbol derecho es más pesado
        if(bfactor > 1) {
            if(balanceFactor(node.right) >= 0) {
                node = leftRotation(node);
            }
            else {
                node.right = rightRotation(node.right);
                node = leftRotation(node);
            }
        }

        if(bfactor < -1) {
            if(balanceFactor(node.left) <= 0) {
                node = rightRotation(node);
            }
            else {
                node.left = leftRotation(node.left);
                node = rightRotation(node);
            }
        }

        return node;
    }

    public Node find(int value) {
        return find(value, root);
    }

    private Node find(int value, Node node) {
        if(node == null || node.value == value)
            return node;
        
        if(value < node.value)
            return find(value, node.left);
        else
            return find(value, node.right);
    }

    public boolean insert(int value) {
        if(find(value) == null){
            root = insert(value, root);
            numOfNodes ++;
            return true;
        } else 
            return false;
    }

    private Node insert(int value, Node node) {
        if(node == null)
            return new Node(value);
        if(value < node.value) {
            node.left = insert(value, node.left);
        } else if (value > node.value){
            node.right = insert(value, node.right);
        }
        updateHeight(node);
        return rebalance(node);
    }

    public boolean deleteNode(int value) {
        if(find(value) != null) {
            root = deleteNode(value, root);
            numOfNodes --;
            return true;
        } else {
            return false;
        }
    }

    private Node deleteNode(int value, Node node) {
        if (node == null) return null;
        if(value < node.value){
            node.left = deleteNode(value, node.left);
            updateHeight(node);
            return node = rebalance(node);
        }
        else if(value > node.value){
            node.right = deleteNode(value, node.right);
            updateHeight(node);
            return node = rebalance(node);
        }

        if(node.left == null && node.right == null) 
            return node = null;
        else if(node.left == null)
            node = node.right;
        else if(node.right == null)
            node = node.left;
        else {
            deleteWithTwo(node);
        }
        updateHeight(node);
        return rebalance(node);
    }

    private Node findMaxL(Node node) {
        while(node.right != null) {
            node = node.right;
        }
        return node;
    }

    private void deleteWithTwo(Node node) {
        Node nwParent = findMaxL(node.left);
        node.value = nwParent.value;

        node.left = deleteNode(nwParent.value, node.left);
    }

    public void imprimirArbol(){
        imprimirRecursivo(root, "", true);
    }

    private void imprimirRecursivo(Node node, String prefijo, boolean esUltimo) {
        if (node == null) return;

        System.out.println(prefijo + (esUltimo ? "└─" : "├─") + node.value);

        String nuevoPrefijo = prefijo + (esUltimo ? "  " : "│ ");

        if (node.right != null || node.left != null) {
            imprimirRecursivo(node.right, nuevoPrefijo, node.left == null);
            imprimirRecursivo(node.left, nuevoPrefijo, true);
        }
    }
}