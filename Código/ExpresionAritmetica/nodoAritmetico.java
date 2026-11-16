package ExpresionAritmetica;

public class nodoAritmetico {
    private nodoAritmetico leftChild;
    private nodoAritmetico rightChild;
    private boolean isNum;
    private String val;

    public nodoAritmetico(String val,boolean isNum){
        this.isNum= isNum;
        this.val=val;
    }

    public nodoAritmetico(String val,boolean isNum, nodoAritmetico leftChild, nodoAritmetico rightChild){
        this(val, isNum);
        this.rightChild= rightChild;
        this.leftChild= leftChild;
    }

    public nodoAritmetico getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(nodoAritmetico leftChild) {
        this.leftChild = leftChild;
    }

    public nodoAritmetico getRightChild() {
        return rightChild;
    }

    public void setRightChild(nodoAritmetico rightChild) {
        this.rightChild = rightChild;
    }

    public boolean isNum() {
        return isNum;
    }

    public void setNum(boolean isNum) {
        this.isNum = isNum;
    }

    public String getVal() {
        return val;
    }

    public void setVal(String val) {
        this.val = val;
    }
    
}
