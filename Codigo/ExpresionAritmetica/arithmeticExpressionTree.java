package ExpresionAritmetica;

import java.util.ArrayList;
import java.util.Stack;
import java.util.List;

public class arithmeticExpressionTree {
    private nodoAritmetico raiz;
    private boolean estaResuelto=false;
    private double answer;
    private List<String>notacionPolacaInversa = new ArrayList<>();

    public arithmeticExpressionTree(String expresion)throws ExpresionInvalidaException{
        expresion =checkAndMakeValidTree(expresion);
        generarArbol(expresion);
    }

    private String checkAndMakeValidTree(String expresion)throws ExpresionInvalidaException{
        expresion= expresion.replace(" ", "");
        expresion= expresion.replace("\t", "");
        if (expresion.isEmpty()) {
            throw new ExpresionInvalidaException("La expresión está vacía");
        }
        int nAperturas=0;
        int nCierres=0;
        for (int i = 0; i < expresion.length(); i++) {
            if (expresion.charAt(i) == '(') {
                nAperturas++;
            }
            if (expresion.charAt(i) == ')') {
                nCierres++;
            }
        }
        if(nAperturas>nCierres){
            throw new ExpresionInvalidaException("Hay más parentesis de apertura que de cierre");
        }
        if(nAperturas<nCierres){
            throw new ExpresionInvalidaException("Hay más parentesis de cierre que de apertura");
        }
        expresion = addMissingMultiplies(expresion);
        expresion = correctSing(expresion);
        return expresion;
    }

    private String addMissingMultiplies(String expresion){
        for (int i = 1; i < expresion.length(); i++) {
            if (expresion.charAt(i) == '(') {
                if(expresion.charAt(i-1)== ')' || Character.isDigit(expresion.charAt(i-1))){
                    return expresion.substring(0,i) + '*' +addMissingMultiplies(expresion.substring(i));              
                }
            }else{
                if(Character.isDigit(expresion.charAt(i)) && expresion.charAt(i-1)==')'){
                    return expresion.substring(0,i) + '*' +addMissingMultiplies(expresion.substring(i));
                }
            }
        }
        return  expresion;
        
    }
    private String correctSing(String expresion){
        expresion = expresion.replace("(-", "(0-").replace("(+", "(");
        if(expresion.charAt(0)=='-'){
            return "0"+expresion;
        }
        if(expresion.charAt(0)=='+'){
            return expresion.substring(1);
        }
        return expresion;
    }

    private void generarArbol(String expresion)throws ExpresionInvalidaException{
        Stack<nodoAritmetico> stackNodos= new Stack<>();
        Stack<Character> stackOperadores= new Stack<>();
        for(int i=0;i<expresion.length(); i++){
            char aux= expresion.charAt(i);
            String cadenaNums = "";
            int longNum=0;
            // PARA EL CASO DE QUE SEA UN NÚMERO
            while (Character.isDigit(aux) || aux == '.') {
                cadenaNums = cadenaNums + aux;
                longNum++;
                if (i + longNum < expresion.length()) { // para evitar la excecpción por acceder fuera de indice
                    aux = expresion.charAt(i + longNum);
                } else {
                    break;
                }
            }
            if (longNum >= 1) {
                try{
                    Double.parseDouble(cadenaNums);
                }catch(NumberFormatException e){
                    throw new ExpresionInvalidaException("La expresión contiene números con doble punto decimal");
                }
                    
                nodoAritmetico nuevo = new nodoAritmetico(cadenaNums, true);
                stackNodos.add(nuevo);
                i += longNum - 1;
                continue;
            }
            
            // CASO DE QUE SEA UN (
            if(aux=='('){
                stackOperadores.add('(');
                continue;
            }

            // CASO DE QUE SEA UN OPERADOR
            if(aux == '*' || aux == '/') precedenciaMultDiv(aux, stackNodos, stackOperadores);
            else if(aux == '+' || aux == '-') precedenciaSumRes(aux, stackNodos, stackOperadores);
            if(aux == '^' || aux == '*' || aux == '/' || aux == '+' || aux == '-'){
                stackOperadores.push(aux);
                continue;
            }
            // CASO DE )
            if(aux == ')'){
                while (!stackOperadores.isEmpty() && stackOperadores.peek()!='(') {
                    char charAux= stackOperadores.peek();
                    stackOperadores.pop();
                    eliminacionDeOpStack(charAux, stackNodos, stackOperadores);
                }
                if (!stackOperadores.isEmpty() && stackOperadores.peek() == '(') {
                    stackOperadores.pop();
                    continue;
                } else {
                    throw new ExpresionInvalidaException("Paréntesis de cierre sin apertura correspondiente )(");
                }
            }
        throw new ExpresionInvalidaException("Se introdujo un caracter especial no reconocido");
        }
        // después de leer toda la expresión , se vacían los operadores que hayan quedado
        while (!stackOperadores.isEmpty()) {
                    char charAux= stackOperadores.peek();
                    stackOperadores.pop();
                    eliminacionDeOpStack(charAux, stackNodos, stackOperadores);
                }
        if(stackNodos.size()==1){
            setRaiz(stackNodos.peek());
            stackNodos.pop();
        }else{
            throw new ExpresionInvalidaException("La expresión aritmética está incompleta o mal formada");
        }
    }

    private  void precedenciaMultDiv(char aux,Stack<nodoAritmetico> stackNodos,Stack<Character> stackOperadores)throws ExpresionInvalidaException{
        while(!stackOperadores.isEmpty() && stackOperadores.peek()!='(' && (stackOperadores.peek()=='*' || stackOperadores.peek()=='/' || stackOperadores.peek()=='^')){
                char unStacked= stackOperadores.peek();
                stackOperadores.pop();
                eliminacionDeOpStack(unStacked, stackNodos, stackOperadores);        
        }
    }

    private void precedenciaSumRes (char aux,Stack<nodoAritmetico> stackNodos,Stack<Character> stackOperadores)throws ExpresionInvalidaException{
        while(!stackOperadores.isEmpty() && stackOperadores.peek()!='('){
                        char unStacked= stackOperadores.peek();
                        stackOperadores.pop();
                        eliminacionDeOpStack(unStacked, stackNodos, stackOperadores);
                    }
    }
    private void eliminacionDeOpStack(char topOp,  Stack<nodoAritmetico> stackNodos,Stack<Character> stackOperadores)throws ExpresionInvalidaException{
        if (stackNodos.size() < 2) {
            throw new ExpresionInvalidaException("Faltan operandos para el operador: " + topOp);
        }
        String topOpStr = "";
        topOpStr= topOpStr+topOp;
        nodoAritmetico aux1= stackNodos.peek();
        stackNodos.pop();
        nodoAritmetico aux2= stackNodos.peek();
        stackNodos.pop();
        nodoAritmetico nuevoNodo = new nodoAritmetico(topOpStr, false, aux2, aux1);
        stackNodos.add(nuevoNodo);
    }

    public double resolver(){
        if(getEstaResuelto()){
            return getAnswer();
        }
        notacionPolacaInversa.clear();
        recorridoPostOrden(raiz);
        operar();
        return getAnswer();
    }

    private void recorridoPostOrden(nodoAritmetico node){
        if (node == null) return;
        recorridoPostOrden(node.getLeftChild());
        recorridoPostOrden(node.getRightChild());
        notacionPolacaInversa.add(node.getVal());
    }
    private void operar(){
        Stack<Double> stack = new Stack<>();
        for(String i:notacionPolacaInversa){
            if(Character.isDigit(i.charAt(0)) || i.charAt(0) == '.'){
                stack.push(Double.parseDouble(i));
            }else{
                Double opDer= stack.pop();
                Double opIzq= stack.pop();
                if(i.charAt(0) == '+'){
                    stack.push(opIzq+opDer);
                    continue;
                }
                if(i.charAt(0) == '-'){
                    stack.push(opIzq-opDer);
                    continue;
                }
                if(i.charAt(0) == '*'){
                    stack.push(opIzq*opDer);
                    continue;
                }
                if(i.charAt(0) == '/'){
                    if (opDer == 0) {
                        throw new ArithmeticException("No se puede resolver, incluye divisón entre cero");
                    }
                    stack.push(opIzq/opDer);
                    continue;
                }
                if(i.charAt(0) == '^'){
                    stack.push(Math.pow(opIzq, opDer));
                    continue;
                }
            }
        }
        setAnswer(stack.pop());
        setEstaResuelto(true);
    }

    public void imprimirArbol() {
        if (raiz == null) {
            System.out.println("El árbol está vacío.");
            return;
        }

        System.out.println("------ Visualización del Árbol ------");
        System.out.println(raiz.getVal() + " (Raíz)");

        if (raiz.getRightChild() != null || raiz.getLeftChild() != null) {
            imprimirRecursivo(raiz.getRightChild(), "", raiz.getLeftChild() == null);
            imprimirRecursivo(raiz.getLeftChild(), "", true);
        }
    }

    private void imprimirRecursivo(nodoAritmetico nodo, String prefijo, boolean esUltimo) {
        if (nodo == null) return;

        System.out.println(prefijo + (esUltimo ? "└─" : "├─") + nodo.getVal());

        String nuevoPrefijo = prefijo + (esUltimo ? "  " : "│ ");

        if (nodo.getRightChild() != null || nodo.getLeftChild() != null) {
            imprimirRecursivo(nodo.getRightChild(), nuevoPrefijo, nodo.getLeftChild() == null);
            imprimirRecursivo(nodo.getLeftChild(), nuevoPrefijo, true);
        }
    }

    public String getNotacionPolacaInversa() {
    return String.join(" ", notacionPolacaInversa);
    }  

    public void setAnswer(double answer) {
        this.answer = answer;
    }
    public double getAnswer() {
        return answer;
    }
    public boolean getEstaResuelto() {
        return estaResuelto;
    }
    public void setEstaResuelto(boolean estaResuelto) {
        this.estaResuelto = estaResuelto;
    }
    public nodoAritmetico getRaiz() {
        return raiz;
    }

    public void setRaiz(nodoAritmetico raiz) {
        this.raiz = raiz;
    }

}
