/* Exercici 2
a) Escriu un programa que llig dos nombres i només mostre la seua suma.
b) Ampli­a'l perquè també mostre la resta dels dos nombres.
c) Afig-hi el producte i la divisió, mostrant cada resultat amb un missatge clar.
d) Afig que, en cas de dividir per zero, no farà l'operació i mostrarà un missatge indicant de l'error. */

import java.util.Scanner;

public class Practise2_2 {
    public static void main(String[] args){
// a) //
        System.out.println("Introduce un número");
        Scanner entrada = new Scanner(System.in);
        int user1 = entrada.nextInt();
        System.out.println("Introduce otro número");
        Scanner entrada2 = new Scanner(System.in);
        float user2 = entrada2.nextFloat();
       
        float suma = user1 + user2;
        float resta = user1 - user2;
        float mult = user1 * user2;
        System.out.println("Holaaaa");
    if (user2 != 0) {
        float div = user1 / user2;
        System.out.println("La suma de los números es " + suma);
        System.out.println("La resta de los números es " + resta);
        System.out.println("La multiplicación de los números es " + mult);
        System.out.println("La división de los números es " + div);
        } else {
        System.out.println("La suma de los números es " + suma);
        System.out.println("La resta de los números es " + resta);
        System.out.println("La multiplicación de los números es " + mult);
        System.out.println("La división no puede hacerse porque no se puede dividir entre cero.");
        }
        entrada.close();
        entrada2.close();
        
        

    }
    

}
