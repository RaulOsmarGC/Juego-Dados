/**
 * Clase para dibujar el dado gráfico.
 * 
 * @author García Cruz Raúl Osmar
 * @version 1.0
 */
public class DadoGrafico
{
    private Square cuadrado;
    private Circle c1;
    private Circle c2;
    private Circle c3;
    private Circle c4;
    private Circle c5;
    private Circle c6;
    
    //Constructor que crea los cuadros
    public DadoGrafico(int x, int y)
    {
        cuadrado = new Square(100, x, y, "yellow", true);
        cuadrado.makeVisible();
        
        c1 = new Circle();
        c2 = new Circle();
        c3 = new Circle();
        c4 = new Circle();
        c5 = new Circle();
        c6 = new Circle();
    }
    
    //Dibujar la cara según la ubicación
    public void dibujarCara(int cara)
    {
        ocultarTodosLosCirculos();
        
        int radio = 15;
        int xCenter = cuadrado.getxPosition() + (cuadrado.getSize() - radio)/2;
        int yCenter = cuadrado.getyPosition() + (cuadrado.getSize() - radio)/2;
        int size = cuadrado.getSize();
        
        
        switch(cara){
            case 1:
                c1 = new Circle(radio, xCenter, yCenter, "green");
                c1.makeVisible();
                break;
                
            case 2:
                c1 = new Circle(radio, xCenter - size/4, yCenter - size/4, "green");
                c2 = new Circle(radio, xCenter + size/4, yCenter + size/4, "green");
                c1.makeVisible();
                c2.makeVisible();
                break;
                
            case 3:
                c1 = new Circle(radio, xCenter - size/4, yCenter - size/4, "green");
                c2 = new Circle(radio, xCenter, yCenter, "green");
                c3 = new Circle(radio, xCenter + size/4, yCenter + size/4, "green");
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                break;
                
            case 4:
                c1 = new Circle(radio, xCenter - size/4, yCenter - size/4, "green");
                c2 = new Circle(radio, xCenter + size/4, yCenter - size/4, "green");
                c3 = new Circle(radio, xCenter - size/4, yCenter + size/4, "green");
                c4 = new Circle(radio, xCenter + size/4, yCenter + size/4, "green");
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                c4.makeVisible();
                break;
                
            case 5:
                c1 = new Circle(radio, xCenter - size/4, yCenter - size/4, "green");
                c2 = new Circle(radio, xCenter + size/4, yCenter - size/4, "green");
                c3 = new Circle(radio, xCenter, yCenter, "green");
                c4 = new Circle(radio, xCenter - size/4, yCenter + size/4, "green");
                c5 = new Circle(radio, xCenter + size/4, yCenter + size/4, "green");
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                c4.makeVisible();
                c5.makeVisible();
                break;
                
            case 6:
                c1 = new Circle(radio, xCenter - size/4, yCenter - size/4, "green");
                c2 = new Circle(radio, xCenter + size/4, yCenter - size/4, "green");
                c3 = new Circle(radio, xCenter - size/4, yCenter, "green");
                c4 = new Circle(radio, xCenter + size/4, yCenter, "green");
                c5 = new Circle(radio, xCenter - size/4, yCenter + size/4, "green");
                c6 = new Circle(radio, xCenter + size/4, yCenter + size/4, "green");
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                c4.makeVisible();
                c5.makeVisible();
                c6.makeVisible();
                break;
        }
    }

    //Oculta los puntos y vuelve a dibujarlos según.
    private void ocultarTodosLosCirculos()
    {
        c1.makeInvisible();
        c2.makeInvisible();
        c3.makeInvisible();
        c4.makeInvisible();
        c5.makeInvisible();
        c6.makeInvisible();
    }
}