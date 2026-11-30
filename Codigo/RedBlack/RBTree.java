package RedBlack;

public class RBTree {
    private RBNode nil;
    private RBNode root;

    /**
     * Inicializa un árbol Rojo-Negro vacío creando el nodo centinela nil
     * y asignándolo como raíz inicial.
     */
    public RBTree() {
        this.nil = new RBNode();

        this.nil.sethIzq(nil);
        this.nil.sethDer(nil);
        this.nil.setPadre(nil);

        this.root = this.nil;
    }

    /**
     * Realiza una rotación simple a la izquierda sobre el nodo x,
     * promoviendo a su hijo derecho para mantener la propiedad de árbol binario de búsqueda.
     *
     * @param x nodo pivote sobre el cual se efectúa la rotación
     */
    private void rotarIzq(RBNode x) {
        RBNode y = x.gethDer();
        x.sethDer(y.gethIzq());

        if (y.gethIzq() != this.nil) {
            y.gethIzq().setPadre(x);
        }

        y.setPadre(x.getPadre());

        if (x.getPadre() == this.nil) {
            this.root = y;
        } else if (x == x.getPadre().gethIzq()) {
            x.getPadre().sethIzq(y);
        } else {
            x.getPadre().sethDer(y);
        }

        y.sethIzq(x);
        x.setPadre(y);
    }

    /**
     * Realiza una rotación simple a la derecha sobre el nodo y,
     * promoviendo a su hijo izquierdo para mantener la propiedad de árbol binario de búsqueda
     *
     * @param y nodo pivote sobre el cual se efectúa la rotación
     */
    private void rotarDer(RBNode y) {
        RBNode x = y.gethIzq();
        y.sethIzq(x.gethDer());
        if (x.gethDer() != this.nil) {
            x.gethDer().setPadre(y);
        }

        x.setPadre(y.getPadre());

        if (y.getPadre() == this.nil) {
            this.root = x;
        } else if (y == y.getPadre().gethDer()) {
            y.getPadre().sethDer(x);
        } else {
            y.getPadre().sethIzq(x);
        }

        x.sethDer(y);
        y.setPadre(x);
    }

    /**
     * Inserta una nueva clave en el árbol como nodo rojo siguiendo las reglas de un ABB
     * y restaura las propiedades Rojo-Negro mediante insertFixup.
     *
     * @param key clave entera a insertar
     * @return true si la inserción fue exitosa, false si la clave ya existía
     */
    public boolean insertar(int key) {
        RBNode nuevoNodo = new RBNode(key, this.nil);
        RBNode padre = this.nil;
        RBNode x = this.root;

        while (x != this.nil) {
            padre = x;
            if (key < x.getKey()) {
                x = x.gethIzq();
            } else if (key > x.getKey()) {
                x = x.gethDer();
            } else {
                System.out.println("No se permite insertar claves duplicadas.");
                return false;
            }
        }

        nuevoNodo.setPadre(padre);

        if (padre == this.nil) {
            this.root = nuevoNodo;
        } else if (key < padre.getKey()) {
            padre.sethIzq(nuevoNodo);
        } else {
            padre.sethDer(nuevoNodo);
        }

        insertFixup(nuevoNodo);
        return true;
    }

    /**
     * Restaura las propiedades del árbol Rojo-Negro tras una inserción
     * mediante recoloreos y rotaciones cuando existen dos nodos rojos consecutivos.
     *
     * @param z nodo recién insertado a partir del cual se verifica el balanceo
     */
    private void insertFixup(RBNode z) {
        while (z.getPadre().isRed()) {
            // El padre es hijo izquierdo del abuelo
            if (z.getPadre() == z.getPadre().getPadre().gethIzq()) {
                RBNode tio = z.getPadre().getPadre().gethDer();

                // Caso 1: El tío es rojo (recoloreo)
                if (tio.isRed()) {
                    z.getPadre().setColor(RBNode.BLACK);
                    tio.setColor(RBNode.BLACK);
                    z.getPadre().getPadre().setColor(RBNode.RED);
                    z = z.getPadre().getPadre();
                } else {
                    // Caso 2: El tío es negro y z es hijo derecho (triángulo)
                    if (z == z.getPadre().gethDer()) {
                        z = z.getPadre();
                        rotarIzq(z);
                    }
                    // Caso 3: El tío es negro y z es hijo izquierdo (línea recta)
                    z.getPadre().setColor(RBNode.BLACK);
                    z.getPadre().getPadre().setColor(RBNode.RED);
                    rotarDer(z.getPadre().getPadre());
                }
            } else {
                // Rama simétrica: El padre es hijo derecho del abuelo
                RBNode tio = z.getPadre().getPadre().gethIzq();

                // Caso 1 simétrico
                if (tio.isRed()) {
                    z.getPadre().setColor(RBNode.BLACK);
                    tio.setColor(RBNode.BLACK);
                    z.getPadre().getPadre().setColor(RBNode.RED);
                    z = z.getPadre().getPadre();
                } else {
                    // Caso 2 simétrico
                    if (z == z.getPadre().gethIzq()) {
                        z = z.getPadre();
                        rotarDer(z);
                    }
                    // Caso 3 simétrico
                    z.getPadre().setColor(RBNode.BLACK);
                    z.getPadre().getPadre().setColor(RBNode.RED);
                    rotarIzq(z.getPadre().getPadre());
                }
            }
        }
        //La raíz siempre debe ser negra
        this.root.setColor(RBNode.BLACK);
    }

    /**
     * Busca de forma iterativa el nodo que contiene la clave indicada.
     *
     * @param key clave entera a localizar
     * @return el nodo encontrado, o el centinela nil si la clave no existe en el árbol
     */
    public RBNode buscar(int key) {
        RBNode actual = this.root;
        while (actual != this.nil && key != actual.getKey()) {
            if (key < actual.getKey()) {
                actual = actual.gethIzq();
            } else {
                actual = actual.gethDer();
            }
        }
        return actual;
    }

    /**
     * Obtiene el nodo con la clave mínima dentro del subárbol cuya raíz es el nodo dado,
     * descendiendo siempre por los hijos izquierdos.
     *
     * @param nodo raíz del subárbol donde se busca el mínimo
     * @return el nodo con la menor clave del subárbol
     */
    private RBNode minimo(RBNode nodo) {
        while (nodo.gethIzq() != this.nil) {
            nodo = nodo.gethIzq();
        }
        return nodo;
    }


    /**
     * Reemplaza el subárbol con raíz en u por el subárbol con raíz en v,
     * actualizando las referencias del padre correspondiente.
     *
     * @param u nodo cuya posición será reemplazada
     * @param v nodo que ocupará el lugar de u
     */
    private void transplantar(RBNode u, RBNode v) {
        if (u.getPadre() == this.nil) {
            this.root = v;
        } else if (u == u.getPadre().gethIzq()) {
            u.getPadre().sethIzq(v);
        } else {
            u.getPadre().sethDer(v);
        }
        v.setPadre(u.getPadre());
    }

    /**
     * Elimina el nodo con la clave especificada utilizando el sucesor inorden cuando tiene dos hijos
     * y ejecuta deleteFixup si el nodo extraído era negro para conservar la altura negra.
     *
     * @param key clave entera a eliminar
     * @return true si el nodo fue eliminado, false si la clave no se encontró
     */
    public boolean eliminar(int key) {
        RBNode z = buscar(key);
        if (z == this.nil) {
            System.out.println("La clave " + key + " no se encuentra en el árbol.");
            return false;
        }

        RBNode y = z;
        RBNode x;
        boolean colorOriginalY = y.getColor();

        if (z.gethIzq() == this.nil) {
            x = z.gethDer();
            transplantar(z, z.gethDer());
        } else if (z.gethDer() == this.nil) {
            x = z.gethIzq();
            transplantar(z, z.gethIzq());
        } else {
            // Sucesor inorden (mínimo del subárbol derecho)
            y = minimo(z.gethDer());
            colorOriginalY = y.getColor();
            x = y.gethDer();

            if (y.getPadre() == z) {
                x.setPadre(y);
            } else {
                transplantar(y, y.gethDer());
                y.sethDer(z.gethDer());
                y.gethDer().setPadre(y);
            }

            transplantar(z, y);
            y.sethIzq(z.gethIzq());
            y.gethIzq().setPadre(y);
            y.setColor(z.getColor());
        }

        // Si se extrajo un nodo negro, se desbalanceó la altura negra
        if (colorOriginalY == RBNode.BLACK) {
            deleteFixup(x);
        }

        return true;
    }

    /**
     * Restaura las propiedades del árbol Rojo-Negro tras eliminar un nodo negro,
     * resolviendo el déficit de altura negra mediante rotaciones y recoloreos.
     *
     * @param x nodo que reemplaza al nodo eliminado y sobre el cual se aplica la reparación
     */
    private void deleteFixup(RBNode x) {
        while (x != this.root && x.isBlack()) {
            if (x == x.getPadre().gethIzq()) {
                RBNode w = x.getPadre().gethDer(); // Hermano

                //El hermano es rojo
                if (w.isRed()) {
                    w.setColor(RBNode.BLACK);
                    x.getPadre().setColor(RBNode.RED);
                    rotarIzq(x.getPadre());
                    w = x.getPadre().gethDer();
                }

                //El hermano es negro y ambos sobrinos son negros
                if (w.gethIzq().isBlack() && w.gethDer().isBlack()) {
                    w.setColor(RBNode.RED);
                    x = x.getPadre();
                } else {
                    // El sobrino derecho es negro y el izquierdo es rojo
                    if (w.gethDer().isBlack()) {
                        w.gethIzq().setColor(RBNode.BLACK);
                        w.setColor(RBNode.RED);
                        rotarDer(w);
                        w = x.getPadre().gethDer();
                    }
                    //El sobrino derecho es rojo
                    w.setColor(x.getPadre().getColor());
                    x.getPadre().setColor(RBNode.BLACK);
                    w.gethDer().setColor(RBNode.BLACK);
                    rotarIzq(x.getPadre());
                    x = this.root; // Termina la reparación
                }
            } else {
                // Rama simétrica
                RBNode w = x.getPadre().gethIzq(); // Hermano

                // Caso 1 simétrico
                if (w.isRed()) {
                    w.setColor(RBNode.BLACK);
                    x.getPadre().setColor(RBNode.RED);
                    rotarDer(x.getPadre());
                    w = x.getPadre().gethIzq();
                }

                // Caso 2 simétrico
                if (w.gethDer().isBlack() && w.gethIzq().isBlack()) {
                    w.setColor(RBNode.RED);
                    x = x.getPadre();
                } else {
                    // Caso 3 simétrico
                    if (w.gethIzq().isBlack()) {
                        w.gethDer().setColor(RBNode.BLACK);
                        w.setColor(RBNode.RED);
                        rotarIzq(w);
                        w = x.getPadre().gethIzq();
                    }
                    // Caso 4 simétrico
                    w.setColor(x.getPadre().getColor());
                    x.getPadre().setColor(RBNode.BLACK);
                    w.gethIzq().setColor(RBNode.BLACK);
                    rotarDer(x.getPadre());
                    x = this.root;
                }
            }
        }
        x.setColor(RBNode.BLACK);
    }


    /**
     * Imprime en consola la estructura jerárquica del árbol mostrando cada clave y su color.
     */
    public void imprimirArbol() {
        if (this.root == this.nil) {
            System.out.println("El árbol está vacío.");
            return;
        }

        String colorRaiz = this.root.isRed() ? "(R)" : "(N)";
        System.out.println(this.root.getKey() + " " + colorRaiz);

        if (this.root.gethDer() != this.nil || this.root.gethIzq() != this.nil) {
            this.imprimirRecursivo(this.root.gethDer(), "", this.root.gethIzq() == this.nil);
            this.imprimirRecursivo(this.root.gethIzq(), "", true);
        }
    }

    /**
     * Recorre recursivamente el árbol en orden inverso (derecho-izquierdo) para imprimir
     * sus ramas con conectores ASCII y su color correspondiente.
     *
     * @param nodo nodo actual a imprimir
     * @param prefijo cadena de indentación acumulada para alinear las ramas
     * @param esUltimo indica si el nodo es el último hijo en su nivel actual
     */
    private void imprimirRecursivo(RBNode nodo, String prefijo, boolean esUltimo) {
        if (nodo == this.nil) {
            return;
        }

        String color = nodo.isRed() ? "(R)" : "(N)";
        System.out.println(prefijo + (esUltimo ? "└─" : "├─") + nodo.getKey() + " " + color);

        String nuevoPrefijo = prefijo + (esUltimo ? "  " : "│ ");

        if (nodo.gethDer() != this.nil || nodo.gethIzq() != this.nil) {
            this.imprimirRecursivo(nodo.gethDer(), nuevoPrefijo, nodo.gethIzq() == this.nil);
            this.imprimirRecursivo(nodo.gethIzq(), nuevoPrefijo, true);
        }
    }

    public RBNode getRoot() {
        return this.root;
    }

    public RBNode getNil() {
        return this.nil;
    }
}