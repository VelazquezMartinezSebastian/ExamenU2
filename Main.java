

public class Main {
    public static void main(String[] args) {
    Pedirdato pd = new  Pedirdato();

    int opc;
       

        do { 
            
        System.out.println("---MENU---");
        System.out.println("1 Crear Mago");
        System.out.println("2 Crear Guerrero");
        System.out.println("3 Mostrar total de personajes");
        System.out.println("4 Salir");
        opc  = pd.pedirEntero("ingresa una opcion", 1, 4);


        if (opc ==1){
            // nombre, edad, raza, nivel, tipoMagia, mana
            Mago m = new Mago(
                pd.pedirCadena("Nombre: "),
                pd.pedirEntero("Edad", 1, 99999),
                pd.pedirCadena("Raza") ,
                pd.pedirEntero("Nivel", 0, 9999),
                pd.pedirCadena("Tipo de Magia :") ,
                pd.pedirEntero("Mana:", 0, 9999)
            );
                m.mostrarInfo();
                m.saludad();
                m.lanzarHechizo();
                m.mostrarMana();
            } else if (opc == 2){

                Guerrero g = new Guerrero(
                    pd.pedirCadena("Nombre: "),
                    pd.pedirEntero("Edad", 0, 999),
                    pd.pedirCadena("Raza: "),
                    pd.pedirEntero("nivel", 0, 999) ,
                    pd.pedirCadena("Arma: "),
                    pd.pedirEntero("Fuerza Inicial: " , 0 , 999)
                );
                g.mostrarInfo();
                g.saludad();
                g.atacar();
                g.entrenarFuerza();
                g.mostrarFuerza();
            }

            else if (opc == 3) {
                System.out.println("Total de personajes : " + Personaje.totalPersonajes);
            }



  

    } while (opc != 4);
}
}

       
