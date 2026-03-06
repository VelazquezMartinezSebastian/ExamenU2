public class Personaje {
    private String nombre;
    private int edad;
    private String raza ; 
    private int nivel = 0;
    static int totalPersonajes = 0;
    public void Personaje() {
        totalPersonajes++;
     
    }
    public Personaje(String nombre, int edad, String raza, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.nivel = nivel;
        totalPersonajes++;

    }
    public void mostrarInfo(){

        System.out.println("---Informacion Personaje--");
        System.out.println("nombre :" + nombre);
        System.out.println("edad :" + edad);
        System.out.println("raza :" + raza);
        System.out.println("Nivel :" + nivel);
    }
    public void saludad(){
        System.out.println("el personaje "+nombre + "saluda al reyno ");
    }

    public void subirNivel(){
        this.nivel += 1;

    }
    public void Entrenar(){
        this.nivel += 2;

    }
    public String getNombre() {
         return nombre;
     }
    public void setNombre(String nombre) {
        
        this.nombre = nombre; 
    }
    public int getEdad() {
         return edad;
     }
    public void setEdad(int edad) {
         this.edad = edad;
     }
    public String getRaza() { return raza; }
    public void setRaza(String raza) {
         this.raza = raza; 
    }
    public int getNivel() {
         return nivel; 
    }
    public void setNivel(int nivel) {
         this.nivel = nivel; 
    }
}


    


