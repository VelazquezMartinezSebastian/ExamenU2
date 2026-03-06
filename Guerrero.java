public class Guerrero extends Personaje {
     protected String arma;
    protected int fuerza;
    
    public Guerrero(String nombre, int edad, String raza, int nivel, String arma, int fuerza) {
        super(nombre, edad, raza, nivel);
        this.arma = arma;
        this.fuerza = fuerza;
    }
    
}
