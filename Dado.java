import java.util.Random;

/**
 * Clase de Dado
 * 
 * @author García Cruz Raúl Osmar
 * @version 1.0
 */
public class Dado
{
    //Generar los 3 dados de forma aleatoria
    //Darle diferentes caras y valores
    private int caras;
    private String colorDado;
    private String colorPuntos;
    public int caraActual;
    

    public Dado()
    {
        caras = 6;
        lanzar();
    }

    public Dado (int cantidadCaras){
        caras = cantidadCaras;
        lanzar();
    }
    
    public int getCaras(){
        return caras;
    }
    
    public int lanzar(){
        Random rmd = new Random();
        caraActual = rmd.nextInt(6)+1;
        return caraActual;

    }
    
    public int getCaraActual(){
        return caraActual;
    }
    
    public String toString(){
        return "dado = " + caraActual;
    }
}
