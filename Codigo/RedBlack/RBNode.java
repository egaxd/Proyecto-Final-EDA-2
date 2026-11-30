package RedBlack;

public class RBNode {
    public static final boolean RED = true;
    public static final boolean BLACK = false;

    private int key;
    private RBNode hIzq;
    private RBNode hDer;
    private RBNode padre;
    private boolean color;

    /**
     * Construye un nodo con todos sus atributos especificados
     *
     * @param key clave entera almacenada en el nodo
     * @param hIzq referencia al hijo izquierdo
     * @param hDer referencia al hijo derecho
     * @param padre referencia al nodo padre
     * @param color color del nodo (RED o BLACK)
     */
    public RBNode(int key, RBNode hIzq, RBNode hDer, RBNode padre, boolean color) {
        this.key = key;
        this.hIzq = hIzq;
        this.hDer = hDer;
        this.padre = padre;
        this.color = color;
    }

    /**
     * Construye un nuevo nodo rojo inicializando sus enlaces hacia el centinela nil
     *
     * @param key clave entera del nodo
     * @param nil nodo centinela utilizado para hojas y padre inicial
     */
    public RBNode(int key, RBNode nil) {
        this.key = key;
        this.hIzq = nil;
        this.hDer = nil;
        this.padre = nil;
        this.color = RED;
    }

    /**
     * Construye el nodo centinela nil de color negro y clave 0
     */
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

    /**
     * Indica si el nodo es de color rojo.
     */
    public boolean isRed() {
        return this.color == RED;
    }

    /**
     * Indica si el nodo es de color negro.
     */
    public boolean isBlack() {
        return this.color == BLACK;
    }

    public void setColor(boolean color) {
        this.color = color;
    }

}
