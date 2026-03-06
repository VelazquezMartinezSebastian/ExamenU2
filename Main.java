
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion  = 0;

        do { 

        Personaje personaje1 = new Personaje(null, 0, null, 0);
        System.out.println("---MENU---");
        System.out.println("1 Crear Mago");
        System.out.println("2 Crear Guerrero");
        System.out.println("3 Mostrar total de personajes");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1 : 
                break;
            case 2 :
                break;
            case 3:
                break;
            default:
                
        }
            
        } while (true);


  



    }

}

       
