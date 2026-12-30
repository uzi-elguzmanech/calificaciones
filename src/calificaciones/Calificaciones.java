/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calificaciones;

import java.util.Scanner;

/**
 *
 * @author hp
 */
public class Calificaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] nota = new double[10];   ///declare el arreglo de 10 casillas
           //nota[i]= calificacion de x vuelta
        for (int i = 0; i < 10; i++) { ///con el bucle for tomo en cuenta que la primera casilla esta posicionada en el 0 por eso <10
             int num = i + 1;  // declaro num como el numero de calificacion sumandole 1 por que empieza desde el 0

            System.out.println("DIGITA LA CALIFICACION NUMERO " + num + ""); // aqui le doy la oracion que se va a repetir hasta hacer 10 casillas con el bucle
            nota[i] = entrada.nextDouble(); // con esto voy guardando cada numero de arreglo al Scanner
            
            while(nota[i]<0|| nota[i]>10){ //mientras que la calificacion de x vuelta sea menor o mayor a 10
                System.out.println("Caracter invalido, volver a escribir numero del 0-10"); //le va a pedir un numero del 0 al 10
                nota[i]=entrada.nextDouble(); //si lo da correcto lo guarda 
            }
        }
        double mayor = 0, menor=10; //aca declare suma igual a cero le asigne ese valor para que vaya sumando las demas calificaciones
        int aprueba=0;
        double promedio;
        promedio = calcularPromedio(nota);
        mayor = buscarMayor(nota);
        menor= buscarMenor(nota);
        aprueba= calAprob(nota);
        System.out.println("El promedio es igual a:" + promedio);
        System.out.println("La calificacion mayor es " + mayor);
        System.out.println("La calificacion menor es " + menor);
        System.out.println("Las calificaciones aprobatorias son: " + aprueba);


    }
    public static double calcularPromedio(double[] nota){
        double suma=0;
        for (int i=0; i<10; i++){
        suma+=nota[i];
        
    }
     return suma/10;
    }
    public static double buscarMayor (double [] nota){
        double mayor=0;
        for (int i=0; i<10; i++){
            if (nota[i]>mayor) {
                mayor = nota[i];
            }
        }
        return mayor;
    }
    public static double buscarMenor (double [] nota){
        double menor=10;
        for (int i=0; i<10; i++){
            if (nota[i]<menor){
                menor=nota[i];
            }
        }
        return menor;
    }
    public static int calAprob (double [] nota){
        int aprobatoria=0;
        for (int i=0; i<10; i++){
            if(nota[i]>=6){
            aprobatoria+=1;
            }
        }
        return aprobatoria;
    }
    
}
