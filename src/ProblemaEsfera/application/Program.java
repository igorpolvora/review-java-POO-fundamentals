package ProblemaEsfera.application;

import java.util.Locale;
import java.util.Scanner;

import ProblemaEsfera.entities.Esfera;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Esfera esfera = new Esfera();

        System.out.print("Enter radius: ");
        esfera.radius = sc.nextDouble();

        System.out.printf("Circumference: %.2f%n", esfera.getCircumference());
        System.out.printf("Volume: %.2f%n", esfera.getVolume());
        System.out.printf("PI value: %.2f%n", esfera.PI);
        

        sc.close();
    }
}
