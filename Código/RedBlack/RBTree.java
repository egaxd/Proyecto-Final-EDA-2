package RedBlack;

public class RBTree {
    private RBNode nil;
    private RBNode root;

    public RBTree() {
        this.nil = new RBNode();

        this.nil.sethIzq(nil);
        this.nil.sethDer(nil);
        this.nil.setPadre(nil);

        this.root = this.nil;
    }

    private void rotarIzq(RBNode x) {
        RBNode y = x.gethDer();
        x.sethDer(y.gethIzq());
        y.sethIzq(x);
    }

    private void rotarDer(RBNode y) {
        RBNode x = y.gethIzq();
        y.sethIzq(x.gethDer());
        x.sethDer(y);
    }

    private void insertar(int key) {
        RBNode nuevoNodo = new RBNode(key, nil);
        RBNode x = this.root;
        while (x != this.nil) {
            if (key > x.getKey()) {
                x = x.gethDer();
            } else if (key < x.getKey()) {
                x = x.gethIzq();
            } else {
                System.out.println("No se permiten insertar claves duplicadas");
                return;
            }
        }
        RBNode padre = x.getPadre();
        nuevoNodo.setPadre(padre);

        if (padre == nil) {
            this.root = nuevoNodo;
        } else if (padre.getKey() > key) {
            padre.sethIzq(nuevoNodo);
        } else {
            padre.sethDer(nuevoNodo);
        }

        insertFixup(nuevoNodo);
    }


    private void insertFixup(RBNode x){};

}