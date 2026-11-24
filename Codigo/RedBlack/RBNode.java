package RedBlack;

public class RBNode {
    public static final boolean RED = true;
    public static final boolean BLACK = false;

    private int key;
    private RBNode hIzq;
    private RBNode hDer;
    private RBNode padre;
    private boolean color;

    public RBNode(int key, RBNode hIzq, RBNode hDer, RBNode padre, boolean color) {
        this.key = key;
        this.hIzq = hIzq;
        this.hDer = hDer;
        this.padre = padre;
        this.color = color;
    }

    public RBNode(int key, RBNode nil) {
        this.key = key;
        this.hIzq = nil;
        this.hDer = nil;
        this.padre = nil;
        this.color = RED;
    }


    //Constructor para el nil
    public RBNode() {
        this.key = 0;
        this.color = BLACK;
    }

    public int getKey() {
        return key;
    }

    public RBNode gethIzq() {
        return hIzq;
    }

    public void sethIzq(RBNode hIzq) {
        this.hIzq = hIzq;
    }

    public RBNode gethDer() {
        return hDer;
    }

    public void sethDer(RBNode hDer) {
        this.hDer = hDer;
    }

    public RBNode getPadre() {
        return padre;
    }

    public void setPadre(RBNode padre) {
        this.padre = padre;
    }

    public boolean getColor(){
        return this.color;
    }

    public boolean isRed() {
        return this.color == RED;
    }

    public boolean isBlack() {
        return this.color == BLACK;
    }

    public void setColor(boolean color) {
        this.color = color;
    }

}
