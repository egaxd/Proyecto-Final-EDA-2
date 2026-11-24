package Execute;

import AVL.ArbolAVL;
import ExpresionAritmetica.ExpresionInvalidaException;
import ExpresionAritmetica.arithmeticExpressionTree;
import RedBlack.RBTree;

public class ejecutar{
    public static void main(String[] args) {
        boolean repetir= true;
        while(repetir){
            System.out.println("==========================================================================");
            System.out.println("                     A R B O L E S  B I N A R I O S");
            System.out.println("==========================================================================");
            System.out.println("Bienvenido al menú de árboles, selecciona la opción que deseas realizar");
            System.out.println("    1)Árbol AVL");
            System.out.println("    2)Árbol Red Black");
            System.out.println("    3)Árbol de Expresión Aritmética");
            System.out.println("    4)Salir del programa");
            int op = Read.intReader();
            arithmeticExpressionTree aritmetricTree= null;
            ArbolAVL arbolAVL = new ArbolAVL();
            RBTree arbolRB = new RBTree();
            switch(op){
                case 1 -> {
                    int opAvl = 0;
                    boolean continuar = true;
                    do{
                        System.out.println("Bienvenido al menú de Árboles AVL");
                        System.out.println("\t1) Agregar una nueva clave");
                        System.out.println("\t2) Buscar un valor");
                        System.out.println("\t3) Eliminar una clave existente");
                        System.out.println("\t4) Mostrar Árbol AVL");
                        System.out.println("\t5) Volver al menú principal");
                        opAvl = Read.intReader();
                        switch (opAvl) {
                            case 1 -> {
                                do{
                                    int value; 
                                    System.out.println("Ingrese el valor de la clave");
                                    value = Read.intReader();
                                    if(arbolAVL.insert(value))
                                        System.out.println("La clave se agregó exitosamente");
                                    else 
                                        System.out.println("La clave ya existe dentro del árbol");
                                    System.out.println("¿Desea agregar otro valor?(Y/N)");  
                                }while(Read.confirmationReader());
                            }
                            case 2 -> {
                                if(arbolAVL.size() > 0){
                                    do{
                                        int value;
                                        System.out.println("Ingrese el valor a buscar");
                                        value = Read.intReader();
                                        if(arbolAVL.find(value) != null)
                                            System.out.println("El numero: "+value+" se encuentra en el árbol");
                                        else
                                            System.out.println("El valor no se encuentra en el árbol");
                                        System.out.println("¿Desea buscar otro valor?(Y/N)");
                                    }while(Read.confirmationReader());
                                } else {
                                    System.out.println("El árbol está vacío, ingresa alguna clave");
                                }
                            }
                            case 3 -> {
                                boolean again = false;
                                do{
                                    if(arbolAVL.size() > 0) {
                                        again = false;
                                        int value;
                                        System.out.println("Ingresa el valor a eliminar");
                                        value = Read.intReader();
                                        if(arbolAVL.deleteNode(value))
                                            System.out.println("El valor: "+value+" ha sido eliminado");
                                        else
                                            System.out.println("El valor no se encuentra en el árbol");
                                        if(arbolAVL.size() > 0){
                                            System.out.println("¿Desea eliminar otra clave? (Y/N)");
                                            again = Read.confirmationReader();
                                        } else {
                                            System.out.println("El árbol se ha vaciado");
                                        }
                                    } else 
                                        System.out.println("El árbol está vacío, ingrese alguna clave");
                                } while(again);
                            }
                            case 4 -> {
                                if(arbolAVL.size() > 0){
                                    arbolAVL.imprimirArbol();
                                } else {
                                    System.out.println("El árbol está vacío, ingrese alguna clave");
                                }
                            }
                            case 5 -> {
                                System.out.println("Volviendo al menú principal...");
                                continuar = false;
                            }
                            default ->{
                                System.out.println("Opción inválida");
                            }
                        }
                    }while(continuar);
                }
                case 2 -> {
                    int opRb = 0;
                    boolean continuar = true;
                    do {
                        System.out.println("Bienvenido al menú de Árboles Red Black");
                        System.out.println("\t1) Agregar una nueva clave");
                        System.out.println("\t2) Eliminar una clave existente");
                        System.out.println("\t3) Mostrar Árbol Red Black");
                        System.out.println("\t4) Volver al menú principal");
                        opRb = Read.intReader();
                        switch (opRb) {
                            case 1 -> {
                                do {
                                    int value;
                                    System.out.println("Ingrese el valor de la clave");
                                    value = Read.intReader();
                                    if (arbolRB.insertar(value)) {
                                        System.out.println("La clave se agregó exitosamente");
                                    }
                                    System.out.println("¿Desea agregar otro valor?(Y/N)");
                                } while (Read.confirmationReader());
                            }
                            case 2 -> {
                                boolean again = false;
                                do {
                                    if (arbolRB.getRoot() != arbolRB.getNil()) {
                                        again = false;
                                        int value;
                                        System.out.println("Ingresa el valor a eliminar");
                                        value = Read.intReader();
                                        if (arbolRB.eliminar(value)) {
                                            System.out.println("El valor: " + value + " ha sido eliminado");
                                        }
                                        if (arbolRB.getRoot() != arbolRB.getNil()) {
                                            System.out.println("¿Desea eliminar otra clave? (Y/N)");
                                            again = Read.confirmationReader();
                                        } else {
                                            System.out.println("El árbol se ha vaciado");
                                        }
                                    } else {
                                        System.out.println("El árbol está vacío, ingrese alguna clave");
                                    }
                                } while (again);
                            }
                            case 3 -> {
                                if (arbolRB.getRoot() != arbolRB.getNil()) {
                                    System.out.println("\n--- Árbol Red Black ---");
                                    arbolRB.imprimirArbol();
                                    System.out.println();
                                } else {
                                    System.out.println("El árbol está vacío, ingrese alguna clave");
                                }
                            }
                            case 4 -> {
                                System.out.println("Volviendo al menú principal...");
                                continuar = false;
                            }
                            default -> {
                                System.out.println("Opción inválida");
                            }
                        }
                    } while (continuar);
                }
                case 3 -> {
                    int opAritm=0;
                    do{
                        System.out.println("Bienvenido al menú de Árboles de expresiones aritméticas");
                        System.out.println("\t1)Introducir una expresión");
                        System.out.println("\t2)Mostrar la expresión");
                        System.out.println("\t3)Resolver");
                        System.out.println("\t4)Mostrar la notación polaca inversa");
                        System.out.println("\t5)Volver al menú principal");
                        System.out.println("Selecciona la opción que deseas realizar:");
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