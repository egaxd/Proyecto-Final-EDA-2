package ExpresionAritmetica;

public class ExpresionInvalidaException extends Exception{
    public ExpresionInvalidaException(){
        super();
    }
    public ExpresionInvalidaException(String s){
        super(s);
    }
}
