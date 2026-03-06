public class Personaje {
    private String nombre;
    private int edad;
    private String raza ; 
    private int nivel;
    static int totalPersonajes = 0;
      public void Personaje() {
     
    }
    public Personaje(String nombre, int edad, String raza, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.nivel = nivel;
        totalPersonajes++;
    }

}
