package Execute;

import ExpresionAritmetica.ExpresionInvalidaException;
import ExpresionAritmetica.arithmeticExpressionTree;

public class ejecutar{
    public static void main(String[] args) {
        boolean repetir= true;
        while(repetir){
            System.out.println("Bienvenido al menú de árboles, selecciona la opción que deseas hacer");
            System.out.println("    1)Árbol AVL");
            System.out.println("    2)Árbol Red Black");
            System.out.println("    3)Árbol de Expresión Aritmética");
            System.out.println("    4)Salir del programa");
            int op = Read.intReader();
            arithmeticExpressionTree aritmetricTree= null;
            switch(op){
                case 1 -> {}
                case 2 -> {}
                case 3 -> {
                    int opAritm=0;
                    do{
                        System.out.println("Bienvenido al menú de árboles de expresiones aritméticas");
                        System.out.println("Selecciona la opción que deseas hacer:");
                        System.out.println("    1)Introducir una expresión");
                        System.out.println("    2)Mostrar la expresión");
                        System.out.println("    3)Resolver");
                        System.out.println("    4)Mostrar la notación polaca inversa");
                        System.out.println("    5)Volver al menú principal");
                        opAritm= Read.intReader();
                        switch(opAritm){
                            case 1 -> {
                                System.out.println("Introduce la expresión:");
                                String s= Read.stringReader();
                                try{
                                    aritmetricTree = new arithmeticExpressionTree(s);
                                }catch(ExpresionInvalidaException e){
                                    System.out.println("Lo sentimos, tu árbol no pudo ser creado, debido a que:");
                                    System.out.println(""+e.getMessage());
                                }
                            }
                            case 2 -> {
                                if(aritmetricTree==null){
                                    System.out.println("Para eso, primero necesitarías introducir una expresión");
                                    break;
                                }
                                aritmetricTree.imprimirArbol();
                            }
                            case 3-> {
                                if(aritmetricTree==null){
                                    System.out.println("Para eso, primero necesitarías introducir una expresión");
                                    break;
                                    }
                                try{
                                    aritmetricTree.resolver();
                                    System.out.println("El resultado es: "+aritmetricTree.getAnswer());
                                }catch(ArithmeticException e){
                                    System.out.println(""+e.getMessage());
                                }
                                    
                                }
                            case 4->{
                                if(aritmetricTree==null){
                                    System.out.println("Para eso, primero necesitarías introducir una expresión");
                                    break;
                                    }
                                try{
                                    aritmetricTree.resolver();
                                    
                                }catch(ArithmeticException e){
                                   
                                }
                                System.out.println("La notación Polaca Inversa es: \n" + aritmetricTree.getNotacionPolacaInversa());
                            }
                            case 5-> {
                                System.out.println("Volviendo al menú principal");
                            }
                            default ->{
                                System.out.println("Opción inválida");
                            }
                        }
                    }while(opAritm!=5);
                    

                }
                case 4 -> {
                    repetir=false;
                    System.out.println("ADIOOOOOOS..... :)");
                }
                default->System.out.println("Opción inválida.");
            }
        }
    }
}