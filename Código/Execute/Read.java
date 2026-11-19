package Execute;

import java.util.Scanner;

public class Read {
    public static final Scanner scan = new Scanner(System.in);

    //Métodos GOATS, no dejan salto de línea en el buffer ni truenan :)
    public static int intReader(){
        String aux ;
        boolean notApproved=false;
        int num=0;
        do{
            try {
                notApproved=false;
                aux = scan.nextLine();
                num = Integer.parseInt(aux);
            } catch (NumberFormatException e) {
                notApproved=true;
                System.out.println("Porfavor, introduce solo números y sin decimales");
                
            }
        }while(notApproved);
        return num;
        
    }

    public static float floatReader(){
        String aux ;
        boolean notApproved=false;
        float num=0;
        do{
            try {
                notApproved=false;
                aux = scan.nextLine();
                num = Float.parseFloat(aux);
            } catch (NumberFormatException e) {
                notApproved=true;
                System.out.println("Porfavor, introduce solo números");
                
            }
        }while(notApproved);
        return num;
        
    }

    public static String stringReader(){
        return scan.nextLine();
    }

    public static boolean confirmationReader() {
        boolean isValid = false;
        char c;
        do{
            c = scan.nextLine().charAt(0);
            if(c == 'y' || c == 'Y' || c == 'n' || c == 'N')
                isValid = true;
            else 
                System.out.println("Error: Ingrese un caracter valido");
        } while(!isValid);
        if(c == 'Y' || c == 'y')
            return true;
        else
            return false;
    }
}
