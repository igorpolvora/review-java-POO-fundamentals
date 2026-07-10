package ProblemaEsfera.entities;

public class Esfera {

    public Double radius;
    public Double PI = 3.14;

    public double getCircumference() {
        return  2 * PI * radius;
    }

    public double getVolume()  {
        return (4.0/3.0) * PI * Math.pow(3, radius);
    }
}