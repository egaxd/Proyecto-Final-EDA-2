package Execute;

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
            switch(op){
                case 1 -> {}
                case 2 -> {}
                case 3 -> {}
                case 4 -> {
                    repetir=false;
                    System.out.println("ADIOOOOOOS..... :)");
                }
                default->System.out.println("Opción inválida.");
            }
        }
    }
}