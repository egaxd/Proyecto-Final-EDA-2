package RedBlack;

public class RBTree{
    private RBNode nil;
    private RBNode root;
    
    public RBTree(){
        this.nil = new RBNode();
        
        this.nil.sethIzq(nil);
        this.nil.sethDer(nil);
        this.nil.setPadre(nil);

        this.root = this.nil;
    }


    







}