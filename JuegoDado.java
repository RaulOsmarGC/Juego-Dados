
/**
 * Clase para poder controlar el juego.
 * 
 * @author García Cruz Raúl Osmar. 
 * @version 1.0
 */
public class JuegoDado
{
    //Creamos objetos de la clase dado.
    private Dado d1;
    private Dado d2;
    private Dado d3;
    
    
    //Creamos los dados.
    public JuegoDado()
    {
        d1 = new Dado();
        d2 = new Dado();
        d3 = new Dado();
    }
    
    
    //Método para lanzar los tres dados,
    private void lanzar3Dados(){
        d1.lanzar();
        d2.lanzar();
        d3.lanzar();
    }
    
    //Método que comprueba si las tres caras son iguales.
    private boolean sonLos3Iguales(){
        if (d1.getCaraActual() == d2.getCaraActual() && d1.getCaraActual() == d3.getCaraActual())
            return true;
        else{
        return false;
        }
    }

    //Método para sumar los tres dados.
    private int suma3Dados(){
        return d1.getCaraActual() + d2.getCaraActual() + d3.getCaraActual();
    }
    
    //Método que verifica si suma de 3 dados supero 14 o si son iguales los 3.
    public boolean ganador(){
        if (suma3Dados() > 14 || sonLos3Iguales()){
            return true;
        }
        else{
        return false;
    }
    }
    
    //Método para dibujar los tres dados en canva según el número de caras de cada uno.
    private void dibujarSetDados(){
        DadoGrafico dado1 = new DadoGrafico(20, 10);
        DadoGrafico dado2 = new DadoGrafico(150, 10);
        DadoGrafico dado3 = new DadoGrafico(270, 10);
        
        dado1.dibujarCara(d1.getCaraActual());
        dado2.dibujarCara(d2.getCaraActual());
        dado3.dibujarCara(d3.getCaraActual());
    }
    
    
    //Clase que ejecuta el jugar y usando una variable ternaria almacena el resultado.
    public void Jugar(){
        lanzar3Dados();
        ganador();
        System.out.println("Tus dados son: ");
        System.out.println("Primer "+ d1);
        System.out.println("Segundo "+ d2);
        System.out.println("Tercer "+ d3);
        dibujarSetDados();
        System.out.println("La suma total es: " + suma3Dados());
        String resultado = ganador()? "Ganaste" : "Perdiste";
        System.out.println(resultado);
    }
    
}
