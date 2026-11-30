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
        return node != null ? node.getHeight() : -1;
    }

    private void updateHeight(Node node) {
        int leftChildH = height(node.getLeft());
        int rightChildH = height(node.getRight());
        node.setHeight(Math.max(leftChildH, rightChildH)+1);
    }

    private int balanceFactor(Node node) {
        return height(node.getRight()) - height(node.getLeft());
    }

    private Node rightRotation(Node node) {
        Node leftChild = node.getLeft();
        node.setLeft(leftChild.getRight());
        leftChild.setRight(node);
        
        updateHeight(node);
        updateHeight(leftChild);

        return leftChild;
    }

    private Node leftRotation(Node node) {
        Node rightChild = node.getRight();
        node.setRight(rightChild.getLeft());
        rightChild.setLeft(node);

        updateHeight(node);
        updateHeight(rightChild);

        return rightChild;
    }

    private Node rebalance(Node node) {
        int bfactor = balanceFactor(node);
        //El subarbol derecho es más pesado
        if(bfactor > 1) {
            if(balanceFactor(node.getRight()) >= 0) {
                node = leftRotation(node);
            }
            else {
                node.setRight(rightRotation(node.getRight()));
                node = leftRotation(node);
            }
        }

        if(bfactor < -1) {
            if(balanceFactor(node.getLeft()) <= 0) {
                node = rightRotation(node);
            }
            else {
                node.setLeft(leftRotation(node.getLeft()));
                node = rightRotation(node);
            }
        }

        return node;
    }

    public Node find(int value) {
        return find(value, root);
    }

    private Node find(int value, Node node) {
        if(node == null || node.getValue() == value)
            return node;
        
        if(value < node.getValue())
            return find(value, node.getLeft());
        else
            return find(value, node.getRight());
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
        if(value < node.getValue()) {
            node.setLeft(insert(value, node.getLeft()));
        } else if (value > node.getValue()){
            node.setRight(insert(value, node.getRight()));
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
        if(value < node.getValue()){
            node.setLeft(deleteNode(value, node.getLeft()));
            updateHeight(node);
            return node = rebalance(node);
        }
        else if(value > node.getValue()){
            node.setRight(deleteNode(value, node.getRight()));
            updateHeight(node);
            return node = rebalance(node);
        }

        if(node.getLeft() == null && node.getRight() == null) 
            return node = null;
        else if(node.getLeft() == null)
            node = node.getRight();
        else if(node.getRight() == null)
            node = node.getLeft();
        else {
            deleteWithTwo(node);
        }
        updateHeight(node);
        return rebalance(node);
    }

    private Node findMaxL(Node node) {
        while(node.getRight() != null) {
            node = node.getRight();
        }
        return node;
    }

    private void deleteWithTwo(Node node) {
        Node nwParent = findMaxL(node.getLeft());
        node.setValue(nwParent.getValue());

        node.setLeft(deleteNode(nwParent.getValue(), node.getLeft()));
    }

    public void imprimirArbol() {
        if (root == null) {
            System.out.println("El árbol está vacío.");
            return;
        }

        System.out.println("------ Visualización del Árbol ------");
        System.out.println(root.getValue() + " (Raíz)");

        if (root.getRight() != null || root.getLeft() != null) {
            imprimirRecursivo(root.getRight(), "", root.getLeft() == null);
            imprimirRecursivo(root.getLeft(), "", true);
        }
    }

    private void imprimirRecursivo(Node node, String prefijo, boolean esUltimo) {
        if (node == null) return;

        System.out.println(prefijo + (esUltimo ? "└─" : "├─") + node.getValue());

        String nuevoPrefijo = prefijo + (esUltimo ? "  " : "│ ");

        if (node.getRight() != null || node.getLeft() != null) {
            imprimirRecursivo(node.getRight(), nuevoPrefijo, node.getLeft() == null);
            imprimirRecursivo(node.getLeft(), nuevoPrefijo, true);
        }
    }
}