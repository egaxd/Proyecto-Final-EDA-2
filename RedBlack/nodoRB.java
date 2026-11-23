package RedBlack;

public class nodoRB {
    private int key;
    private nodoRB hIzq;
    private nodoRB hDer;
    private nodoRB padre;
    private boolean color;

    //Para esta implementación RED = true ; BLACK = false
    public nodoRB(int key, nodoRB hIzq, nodoRB hDer, nodoRB padre, boolean color){
        this.key = key;
        this.hIzq = hIzq;
        this.hDer = hDer;
        this.padre = padre;
        this.color = true;
    }

    public int getKey() {
        return key;
    }

    public nodoRB gethIzq() {
        return hIzq;
    }

    public void sethIzq(nodoRB hIzq) {
        this.hIzq = hIzq;
    }

    public nodoRB gethDer() {
        return hDer;
    }

    public void sethDer(nodoRB hDer) {
        this.hDer = hDer;
    }

    public nodoRB getPadre() {
        return padre;
    }

    public void setPadre(nodoRB padre) {
        this.padre = padre;
    }

    public boolean isColor() {
        return color;
    }

    public void setColor(boolean color) {
        this.color = color;
    }

}
