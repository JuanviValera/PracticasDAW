import java.util.Scanner;

public class Practise2_1 {
   public static void main(String[] args){
   /* Exercici 1
a) Escriu un programa que imprimisca l'àrea d'un quadrat de costat 5.
b) Modifica'l perquè el costat del quadrat s'introduïsca per teclat i es mostre l'àrea corresponent.
c) Afig-hi el càlcul i la mostra del perímetre del mateix quadrat.
    */

   // a) 
    int side = 5;
    int area = side * side;
    System.out.println("El area de un cuadrado con lados de 5 cm es de " + area + " cm2");
   // b)
    System.out.println("Escribe los centímetros que tiene el lado de un cuadrado");
    Scanner entrada = new Scanner(System.in);
    int userSide = entrada.nextInt();
    area = userSide * userSide;
    System.out.println("El area al cuadrado de tu cuadrado es de " + area + " cm");
   // c)
    int perimeter = userSide * 4;
    System.out.println("Además, el perímetro de tu cuadrado es " + perimeter + " cm");

    entrada.close();
    }
}
